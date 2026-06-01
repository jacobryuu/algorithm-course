# 12: 最短経路

## 1. モジュールタイトルと概要
最短経路問題はネットワーク設計、配送、依存コスト最小化、推薦探索など広範に現れる。本モジュールでは単一始点・全点対の両方を扱い、Dijkstra の正しさ証明、Bellman-Ford による負閉路検出、Floyd-Warshall の動的計画的解釈までを丁寧に学ぶ。

## 2. 学習目標
- 辺重み条件に応じて適切な最短路アルゴリズムを選べる
- Dijkstra が非負辺重みでのみ正しい理由を証明できる
- Bellman-Ford の緩和原理と負閉路検出を説明できる
- Floyd-Warshall を DP として理解できる
- 復元用 parent 配列の管理と path reconstruction を実装できる
- グラフ密度・頂点数・辺数に応じた実務的選択ができる

## 3. 理論解説
### 1. 緩和という統一原理
最短路アルゴリズムの多くは、辺 `(u,v,w)` に対して `dist[v] > dist[u] + w` なら更新する、という緩和操作を核に持つ。違いは「どの順序で緩和するか」にある。Dijkstra は現在もっとも確からしい頂点から確定し、Bellman-Ford は全辺緩和を繰り返し、Floyd-Warshall は中継頂点集合を増やしながら全点対を更新する。

### 2. Dijkstra の正しさ
非負重み条件の下では、優先度付きキューから最小 dist の頂点 `u` を取り出した時点で、その値は最終確定である。証明はカットの議論に近い。もし `u` より短い未発見経路があると仮定すると、その経路上で確定済み集合から未確定集合へ初めて出る辺を考えたとき、非負重みによりその未確定頂点の dist は `u` より小さくなるはずで、`u` が最小という選択に矛盾する。負辺があるとこの論理が壊れる。

### 3. Bellman-Ford と負閉路
Bellman-Ford は「長さ k 以下の辺数で到達する最短路」を段階的に確定する DP とみなせる。単純路は高々 `V-1` 辺なので、`V-1` 回の全辺緩和で最短路が確定する。さらに V 回目でも更新が起きるなら、負閉路によりいくらでも距離を下げられることを意味する。負閉路伝播ノードの扱いまで含めると、金融・裁定・依存コスト異常検知などに応用できる。

### 4. Floyd-Warshall の DP 解釈
`dist[i][j][k]` を「中継に 1..k の頂点のみを許す最短路長」と定義すると、`dist[i][j][k] = min(dist[i][j][k-1], dist[i][k][k-1] + dist[k][j][k-1])` が得られる。三重ループは単なる力技ではなく、許可する中継集合を増やす DP である。負閉路は `dist[i][i] < 0` で検出できる。

## 4. 主要アルゴリズム/手法
### 1. Dijkstra
非負重みグラフに対する単一始点最短路。優先度付きキューで最小暫定距離を選ぶ。

```text
function dijkstra(graph, s):
    dist = [INF] * n
    dist[s] = 0
    pq = minHeap([(0, s)])
    while pq not empty:
        (d, v) = pq.pop()
        if d != dist[v]: continue
        for (to, w) in graph[v]:
            if dist[to] > d + w:
                dist[to] = d + w
                pq.push((dist[to], to))
    return dist
```

### 2. Bellman-Ford
全辺緩和を V-1 回繰り返す。V 回目で更新があれば負閉路到達可能。

```text
function bellmanFord(edges, n, s):
    dist = [INF] * n
    dist[s] = 0
    for i in range(1, n):
        updated = false
        for (u, v, w) in edges:
            if dist[u] != INF and dist[v] > dist[u] + w:
                dist[v] = dist[u] + w
                updated = true
        if not updated: break
    return dist
```

### 3. Floyd-Warshall
全点対最短路を O(n^3) で求める。中継点集合の拡張 DP。

```text
function floydWarshall(dist):
    for k in range(0, n):
        for i in range(0, n):
            for j in range(0, n):
                dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])
    return dist
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Dijkstra（binary heap） | O((V+E) log V) | O(V) | 非負辺限定 |
| Bellman-Ford | O(VE) | O(V) | 負辺対応 |
| Floyd-Warshall | O(V^3) | O(V^2) | 全点対最短路 |
| path reconstruction | O(length) | O(V) or O(V^2) | parent 行列/配列利用 |

## 6. 実世界での応用例
- ネットワークルーティング、配送経路最適化
- 依存関係コスト最小化、料金最適化
- ナレッジグラフや推薦グラフ上の近傍探索
- 負閉路を用いた裁定機会検出や不整合検知

## 7. 演習問題リスト
- ★★: 重み非負グラフに Dijkstra を実装する
- ★★★: parent 配列を持って最短路を復元する
- ★★★: Bellman-Ford で負辺を含むグラフを処理する
- ★★★★: V 回目の更新で負閉路を検出し、影響ノードを列挙する
- ★★★★: Floyd-Warshall で全点対最短路を求める
- ★★★★★: Dijkstra の正しさ証明を非負性条件とともに文章化する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, shortest paths chapters
- Jon Kleinberg, Éva Tardos, *Algorithm Design*, shortest path chapter
- cp-algorithms on Dijkstra, Bellman-Ford, Floyd-Warshall
- Classical proofs of Dijkstra correctness and negative cycle analysis notes
