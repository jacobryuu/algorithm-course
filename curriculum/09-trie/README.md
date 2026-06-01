# 09: Trie（トライ木）

## 1. モジュールタイトルと概要
Trie は文字列集合を prefix ごとに共有するデータ構造であり、前方一致検索・辞書管理・オートコンプリートで強力な表現力を持つ。本モジュールでは prefix tree の基本から圧縮表現、頻度情報の保持、検索品質とのトレードオフまでを扱う。

## 2. 学習目標
- Trie のノード構造と prefix 共有の意味を説明できる
- insert/search/prefix query を実装できる
- 固定配列・HashMap・圧縮 Trie の実装差を比較できる
- メモリ使用量と検索速度のトレードオフを説明できる
- オートコンプリートで順位付け情報を持たせる設計を理解する
- Unicode や大文字小文字正規化の実務課題を考慮できる

## 3. 理論解説
### 1. Trie の価値は prefix の共有にある
文字列集合を単なる list として保持すると、前方一致検索は各候補を個別比較する必要がある。Trie では共通 prefix を 1 本の経路で共有するため、検索コストは語彙数ではなくクエリ長に依存する。これは大規模辞書や補完候補生成で特に有効である。

### 2. 実装選択とメモリ効率
アルファベットが小さいなら固定長配列が高速だが、疎な文字集合ではメモリ浪費が大きい。HashMap ベースは柔軟だが定数因子が増え、圧縮 Trie や radix tree は単一路をまとめてメモリを節約できる。運用では単純な Big-O だけでなく、ノード数・分岐度・キャッシュ局所性まで見る必要がある。

### 3. 検索品質への拡張
オートコンプリートでは存在判定だけでなく、prefix 下の人気上位候補を早く返したい。このため各ノードに頻度、top-k 候補、最終更新時刻などを持たせる設計がある。アルゴリズム的には Trie 上の探索問題だが、プロダクトではランキング、正規化、言語ごとの tokenization と密接に結びつく。

## 4. 主要アルゴリズム/手法
### 1. Trie insert
文字列を 1 文字ずつ辿り、存在しない遷移を生成する。終端フラグで単語完結を区別する。

```text
function insert(root, word):
    cur = root
    for ch in word:
        if ch not in cur.next:
            cur.next[ch] = Node()
        cur = cur.next[ch]
    cur.isWord = true
```

### 2. Prefix search
prefix の終端ノードまで降り、その部分木を DFS/BFS で列挙する。オートコンプリートの基本。

```text
function startsWith(root, prefix):
    cur = root
    for ch in prefix:
        if ch not in cur.next: return []
        cur = cur.next[ch]
    return collect(cur, prefix)
```

### 3. 圧縮 Trie の辺圧縮
分岐のない単一路をまとめて 1 辺ラベルにする。ノード数削減に効く。

```text
function compress(node):
    for child in node.children:
        compress(child)
    while node has single child and not node.isWord:
        merge node with its child label
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| insert/search | O(L) | O(total chars) | L は文字列長 |
| prefix existence | O(P) | O(1) | P は prefix 長 |
| 候補列挙 | O(P + output) | O(depth) | 出力依存 |
| 圧縮 Trie 構築 | O(total chars) | 削減 | 分岐の少ない辞書で有効 |

## 6. 実世界での応用例
- 検索ボックスのオートコンプリート
- 辞書ベースフィルタリング、禁止語検知
- ルーティングプレフィックスや設定キー管理
- 入力補完やコマンドパレットの prefix 検索

## 7. 演習問題リスト
- ★★: Trie の insert/search を実装する
- ★★★: prefix 一致候補を列挙するオートコンプリートを作る
- ★★★: 削除操作を実装し、不要ノードを掃除する
- ★★★★: 固定配列実装と HashMap 実装のメモリ/速度を比較する
- ★★★★: 頻度付き top-k オートコンプリートを設計する
- ★★★★★: 圧縮 Trie / radix tree を実装し、通常 Trie と比較する

## 8. 参考文献・推薦リソース
- Algorithms texts covering tries and radix trees
- cp-algorithms on trie-based string dictionaries
- Information retrieval system design notes for autocomplete
- Open-source implementations of radix trees and prefix indexes
