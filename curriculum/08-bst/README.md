# 08: 二分探索木・BST

## 1. モジュールタイトルと概要
BST は順序付き集合・マップの基礎であり、探索・挿入・削除と順序操作を両立する。本モジュールでは BST invariant、回転、自己平衡木の発想、AVL/Red-Black Tree の設計思想を学び、Java TreeMap の背後にある抽象を理解する。

## 2. 学習目標
- BST の順序不変条件を正確に説明できる
- 探索・挿入・削除を再帰/反復の両方で実装できる
- in-order traversal がソート順を与える理由を説明できる
- 回転操作が順序を保存することを理解する
- AVL と Red-Black Tree のバランス戦略の違いを説明できる
- TreeMap / TreeSet の使いどころをハッシュ系構造と比較できる

## 3. 理論解説
### 1. BST invariant と順序操作
任意ノード `x` について、左部分木の全キーが `key[x]` 未満、右部分木の全キーが `key[x]` 超過である、というのが BST の不変条件である。この条件により探索は毎回 1 辺だけ降下すればよく、in-order traversal でキーが昇順に得られる。順序付き predecessor / successor / range query が自然に実現できる点がハッシュテーブルとの決定的差分である。

### 2. 削除の難しさと回転
削除では、子 0 個・1 個・2 個の場合で処理が異なる。特に 2 子を持つノード削除では、通常 successor で置換してから局所的に削除する。回転は木の形だけを変え、in-order 順序を保存する操作である。これが自己平衡木の中核となる。

### 3. 自己平衡木の設計思想
AVL は高さ差制約を厳密に保ち、高速探索と引き換えに更新時の回転がやや多い。Red-Black Tree は色制約により「十分に」平衡を維持し、更新時コストと実装複雑性のバランスを取る。ライブラリ利用時にも、この設計思想を知ることで性能期待値やイテレータ特性を正しく理解できる。

## 4. 主要アルゴリズム/手法
### 1. BST 探索
現在ノードのキーと比較し、片側部分木だけを辿る。木高 h に依存して O(h)。

```text
function search(root, key):
    cur = root
    while cur != null:
        if key == cur.key: return cur
        if key < cur.key: cur = cur.left
        else: cur = cur.right
    return null
```

### 2. BST 削除
2 子ノードでは successor を使う実装が定番。局所変形で invariant を維持する。

```text
function delete(root, key):
    if root == null: return null
    if key < root.key: root.left = delete(root.left, key)
    elif key > root.key: root.right = delete(root.right, key)
    else:
        if root.left == null: return root.right
        if root.right == null: return root.left
        s = minNode(root.right)
        root.key = s.key
        root.right = delete(root.right, s.key)
    return root
```

### 3. 右回転
自己平衡木で頻出する基本操作。部分木の in-order 順序を保ったまま高さを調整する。

```text
function rotateRight(y):
    x = y.left
    T2 = x.right
    x.right = y
    y.left = T2
    updateMetadata(y)
    updateMetadata(x)
    return x
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| BST 探索/挿入/削除（平均） | O(log n) | O(1) | ランダムに近い形状 |
| BST 探索/挿入/削除（最悪） | O(n) | O(1) | 片側に偏る場合 |
| AVL / Red-Black 操作 | O(log n) | O(1) | 高さ制御あり |
| in-order traversal | O(n) | O(h) | 再帰スタック |
| range query | O(log n + k) | O(h) | k は出力件数 |

## 6. 実世界での応用例
- 順序付きマップ、ランキング、nearest key 検索
- データベースインデックスの簡易モデル理解
- TreeMap による floor/ceiling query
- イベントスケジュールや時間区間の管理

## 7. 演習問題リスト
- ★★: BST の探索と挿入を実装する
- ★★★: in-order traversal でソート順が得られることを確認する
- ★★★: BST 削除を 3 ケースに分けて実装する
- ★★★★: AVL 木の単回転・二重回転を図示して説明する
- ★★★★: TreeMap を用いて online interval 管理を実装する
- ★★★★★: Red-Black Tree の色制約が高さ O(log n) を保証する理由を整理する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, binary search trees and red-black trees
- Mark Allen Weiss, *Data Structures and Algorithm Analysis*, AVL/BST chapters
- OpenJDK TreeMap source code
- Tarjan and related balanced tree lecture notes
