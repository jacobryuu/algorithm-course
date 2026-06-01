# 03: 連結リスト

## 1. モジュールタイトルと概要
連結リストは CPU キャッシュ効率の面では配列に劣る一方、ポインタ操作・所有権・破壊的更新の理解を鍛える格好の教材である。本モジュールでは singly/doubly linked list の不変条件、ダミーノード設計、Floyd の循環検出法、反転、マージといった基礎操作を通じて、参照の付け替えがもたらす局所的な正しさと全体構造の一貫性を扱う。

## 2. 学習目標
- 連結リストのノード不変条件と終端条件を明確に説明できる
- ダミーヘッド・テイルポインタの設計メリットを理解する
- Floyd の循環検出法を数式で説明できる
- 反転・分割・マージを破壊的更新で安全に実装できる
- null 処理・単一ノード・偶奇長などの境界条件を網羅できる
- 配列と比較したときの性能特性と適用場面を説明できる

## 3. 理論解説
### 1. 連結リストで最重要なのは局所更新の正当化
連結リスト操作では、各ステップで変更する参照は数本に過ぎない。しかし、その数本が壊れると以後のノードが全て到達不能になる。したがって「更新前に次ノードを退避する」「切り離してから繋ぐ」「ループ不変条件として処理済み部分と未処理部分を分離する」といった手順が重要になる。これは実務の mutable graph 操作や lock-free 構造にも通じる。

### 2. Floyd の循環検出法
遅いポインタが 1 ステップ、速いポインタが 2 ステップで進むとする。循環に入った後、両者の距離差は各反復で 1 ずつ縮まり、巡回長を法として必ず一致する。さらに、会合点から片方を head に戻して同速で進めると、循環の入口で再会する。これは、head から入口までの距離を `μ`、循環長を `λ`、会合までの周回数を `k` とすると `2(μ + x) = μ + x + kλ` から `μ = kλ - x` が導かれるためである。

### 3. 反転とマージの一般化
反転は「前向き参照を一時的に逆向きへ張り替える」操作であり、`prev / curr / next` の 3 ポインタで表現できる。ソート済みリストのマージは、ダミーノードを使うことで先頭特別扱いを消せる。これらのパターンは、k-group reverse、merge sort on list、LRU キャッシュの双方向連結リスト実装などへ自然に拡張できる。

## 4. 主要アルゴリズム/手法
### 1. Floyd の循環検出
追加メモリ O(1) で cycle の有無と入口位置を求める。ハッシュ集合による訪問管理より空間効率が高い。

```text
function findCycleStart(head):
    slow = head
    fast = head
    while fast != null and fast.next != null:
        slow = slow.next
        fast = fast.next.next
        if slow == fast: break
    if fast == null or fast.next == null: return null
    slow = head
    while slow != fast:
        slow = slow.next
        fast = fast.next
    return slow
```

### 2. 単方向リスト反転
処理済み部分を `prev`、未処理部分の先頭を `curr` として管理する。各反復で辺を一つ反転させる。

```text
function reverse(head):
    prev = null
    curr = head
    while curr != null:
        nxt = curr.next
        curr.next = prev
        prev = curr
        curr = nxt
    return prev
```

### 3. ソート済みリストのマージ
ダミーノードにより先頭ノード選択の分岐を排除する。merge sort on linked list の核となる手法。

```text
function merge(a, b):
    dummy = Node()
    tail = dummy
    while a != null and b != null:
        if a.val <= b.val:
            tail.next = a
            a = a.next
        else:
            tail.next = b
            b = b.next
        tail = tail.next
    tail.next = a if a != null else b
    return dummy.next
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| 先頭挿入/削除 | O(1) | O(1) | 参照付け替えのみ |
| 末尾アクセス（tail なし） | O(n) | O(1) | 線形走査が必要 |
| 反転 | O(n) | O(1) | 各辺を 1 回だけ反転 |
| 循環検出 | O(n) | O(1) | Floyd 法 |
| 2 リストマージ | O(n+m) | O(1) | 破壊的更新 |

## 6. 実世界での応用例
- LRU キャッシュの eviction 管理（双方向連結リスト + ハッシュテーブル）
- メモリアロケータや free list の管理
- lock-free queue のポインタ更新と ABA 問題理解の前提
- ストリーム処理での順序保持と逐次マージ

## 7. 演習問題リスト
- ★★: 単方向連結リストを反転する関数を実装し、境界条件を列挙する
- ★★★: 中央ノードの検出を fast/slow pointer で実装する
- ★★★: ソート済み 2 リストのマージをダミーノード付きで実装する
- ★★★★: 循環検出と循環開始ノード特定を Floyd 法で実装し、正しさを証明する
- ★★★★: 連結リストが回文かを O(1) 追加メモリで判定する
- ★★★★★: 双方向連結リストを使った LRU キャッシュを設計し、操作ごとの計算量を示す

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, linked list basics
- Robert Sedgewick, Kevin Wayne, *Algorithms*, elementary data structures
- William Fiset’s notes on linked list patterns and Floyd cycle detection
- Papers and blog posts on LRU cache implementations in production systems
