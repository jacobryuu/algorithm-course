# 07: ヒープ・優先度付きキュー

## 1. モジュールタイトルと概要
ヒープと優先度付きキューは「常に最も重要なものを先に処理する」ための基盤であり、Top-K 抽出、スケジューリング、グラフアルゴリズム、外部ソートなど広範な用途を持つ。本モジュールでは heap invariant、heapify の O(n) 証明、Binary Heap を核とした応用を扱う。

## 2. 学習目標
- Binary Heap の構造条件と順序条件を説明できる
- build-heap が O(n) である理由を証明できる
- insert / extract-min / decrease-key の設計を理解する
- Top-K、k-way merge、スケジューリング問題に適用できる
- PriorityQueue の比較器設計と安定性の注意点を理解する
- ヒープ以外の優先度付きキュー実装とのトレードオフを説明できる

## 3. 理論解説
### 1. Heap invariant
Binary Heap は完全二分木形状を配列に詰めて保持し、親が子以下（min-heap）または以上（max-heap）という局所順序だけを守る。完全なソート順序は不要だが、根が全体最小/最大であることが保証される。この「必要十分な順序制約」が O(log n) 更新を可能にする。

### 2. build-heap の O(n) 証明
直感的には各ノードで sift-down を行うため O(n log n) に見えるが、実際には高さ h のノード数は高々 `n / 2^{h+1}` であり、総コストは `Σ_h (n / 2^{h+1}) * O(h) = O(n)` となる。これは「深いノードほど多いが修正距離が短い」ためであり、システム設計でも頻度×コストの積で総コストを評価する発想に通じる。

### 3. 優先度付き処理の設計視点
優先度付きキューは単なる最小値抽出器ではなく、「次に処理すべき仕事のルール」を具現化する構造である。Dijkstra では暫定距離最小、スケジューラでは期限や価値、Top-K ではしきい値管理に使う。比較器が仕様そのものになるため、順位の一貫性と tie-breaking を明文化する必要がある。

## 4. 主要アルゴリズム/手法
### 1. Heapify / Build-Heap
最下段の内部ノードから逆順に sift-down する。逐次 insert より効率が良い。

```text
function buildHeap(a):
    for i in range(parent(len(a)-1), -1, -1):
        siftDown(a, i)
```

### 2. ストリーム Top-K
サイズ k の min-heap を維持し、上位 k 個だけ残す。全件保持しないためメモリ効率が良い。

```text
function topK(stream, k):
    pq = minHeap()
    for x in stream:
        if pq.size() < k:
            pq.push(x)
        elif x > pq.min():
            pq.pop()
            pq.push(x)
    return pq
```

### 3. k-way merge
複数のソート済み列の先頭だけをヒープに載せることで、全体を O(N log k) でマージする。外部ソートの基本手法。

```text
function mergeK(lists):
    pq = minHeap()
    for each list i:
        if list i not empty: pq.push((list[i][0], i, 0))
    out = []
    while pq not empty:
        (x, i, j) = pq.pop()
        out.append(x)
        if j + 1 < len(list[i]):
            pq.push((list[i][j+1], i, j+1))
    return out
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| build-heap | O(n) | O(1) | 配列 in-place |
| insert | O(log n) | O(1) | sift-up |
| extract-min/max | O(log n) | O(1) | sift-down |
| peek | O(1) | O(1) | 根参照 |
| Top-K on stream | O(n log k) | O(k) | n 件処理 |

## 6. 実世界での応用例
- スケジューラ、ジョブキュー、レート制御
- 検索結果やランキングの Top-K 集約
- 外部ソート、ログ統合、複数シャードのマージ
- Dijkstra・A*・イベントシミュレーション

## 7. 演習問題リスト
- ★★: 配列から min-heap を構築し、heap invariant を確認する
- ★★★: Top-K 問題を固定サイズヒープで解く
- ★★★: k 個のソート済みリストを k-way merge で統合する
- ★★★★: 期限付きジョブの最大化問題に優先度付きキューを適用する
- ★★★★: build-heap が O(n) であることを証明する
- ★★★★★: Binary Heap と TreeSet/skip list ベース実装のトレードオフを比較する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, heaps and priority queues
- Knuth, *TAOCP* Vol. 3, priority queues
- Sedgewick & Wayne, *Algorithms*, heapsort and priority queues
- External sorting literature and production-grade merge scheduler design notes
