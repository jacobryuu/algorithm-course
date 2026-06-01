# 11: BFS/DFS

## 1. モジュールタイトルと概要
BFS と DFS はグラフ探索の二本柱であり、到達可能性、層構造、閉路検出、トポロジカル順序、二部判定などの多くがこの 2 手法から導かれる。本モジュールでは探索木・辺分類・訪問状態管理を理解し、グラフ問題の最初の武器として使いこなす。

## 2. 学習目標
- BFS と DFS の探索順序の違いを説明できる
- visited 状態管理と再訪防止を安全に実装できる
- 連結成分、閉路、二部グラフ判定を実装できる
- トポロジカルソートの 2 手法を比較できる
- 有向/無向グラフでの辺の意味を整理できる
- 隣接リスト表現とグラフサイズ依存の計算量を説明できる

## 3. 理論解説
### 1. BFS は層、DFS は構造
BFS は始点からの距離が 0,1,2,... と層状に広がるため、無重みグラフ最短路に適している。DFS は深く潜って戻るため、再帰構造や back edge の発見、トポロジカルソート、橋/関節点解析の土台になる。どちらも `O(V+E)` だが、得られる副産物が異なる。

### 2. DFS の辺分類
有向グラフでは tree edge / back edge / forward edge / cross edge が現れる。特に back edge の存在は閉路の証拠になる。再帰スタック上かどうかを 3 色管理（white/gray/black）すると、閉路検出を安全に実装できる。これは並行処理の状態遷移管理に近い発想である。

### 3. トポロジカルソートと DAG
DAG では依存関係に従って線形順序を取れる。DFS 帰りがけ順を逆にする方法と、入次数 0 を順に剥がす Kahn 法の 2 系統がある。Kahn 法はストリーミングや build system 的発想に近く、閉路検出も「最後まで剥がし切れない」として理解しやすい。

## 4. 主要アルゴリズム/手法
### 1. BFS
キューを使って距離層ごとに探索する。無重み最短路の標準手法。

```text
function bfs(graph, s):
    dist = [INF] * n
    dist[s] = 0
    q = queue([s])
    while q not empty:
        v = q.pop()
        for to in graph[v]:
            if dist[to] == INF:
                dist[to] = dist[v] + 1
                q.push(to)
    return dist
```

### 2. DFS による閉路検出
gray ノードへの遷移が back edge を意味し、有向閉路を検出できる。

```text
function dfs(v):
    color[v] = GRAY
    for to in graph[v]:
        if color[to] == GRAY: return true
        if color[to] == WHITE and dfs(to): return true
    color[v] = BLACK
    return false
```

### 3. Kahn 法によるトポロジカルソート
入次数 0 ノードを逐次取り出す。依存関係解決に直感的。

```text
function topo(graph):
    indeg = computeIndegrees(graph)
    q = queue(all vertices with indeg 0)
    order = []
    while q not empty:
        v = q.pop()
        order.append(v)
        for to in graph[v]:
            indeg[to] = indeg[to] - 1
            if indeg[to] == 0: q.push(to)
    return order
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| BFS | O(V+E) | O(V) | キューと距離配列 |
| DFS | O(V+E) | O(V) | 再帰/明示スタック |
| 連結成分分解 | O(V+E) | O(V) | 未訪問頂点から反復 |
| トポロジカルソート | O(V+E) | O(V) | DAG 限定 |
| 二部グラフ判定 | O(V+E) | O(V) | BFS/DFS で 2 色塗り |

## 6. 実世界での応用例
- ビルド依存解決、ジョブ依存管理
- グラフ到達可能性、権限継承、ルーティング解析
- ソーシャルグラフや障害伝播の成分分析
- 状態遷移図の検証、閉路検知

## 7. 演習問題リスト
- ★★: 無向グラフの連結成分数を BFS/DFS で求める
- ★★★: 有向グラフの閉路検出を 3 色 DFS で実装する
- ★★★: グラフが二部グラフかを BFS で判定する
- ★★★★: Kahn 法と DFS ベースのトポロジカルソートを比較する
- ★★★★: グリッド迷路の最短手数を BFS で求める
- ★★★★★: 強連結成分分解へ DFS をどう拡張するか整理する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, graph traversal chapters
- Jon Kleinberg, Éva Tardos, *Algorithm Design*, graphs basics
- cp-algorithms on BFS, DFS, topological sorting, bipartite graphs
- Engineering articles on dependency graph scheduling
