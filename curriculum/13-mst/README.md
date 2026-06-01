# 13: 最小全域木

## 1. モジュールタイトルと概要
最小全域木（MST）は、重み付き無向グラフを最小コストで連結する基礎問題であり、ネットワーク敷設、クラスタリング、近似アルゴリズムの基盤として重要である。本モジュールでは cut property / cycle property を中心に、Kruskal と Prim の正しさを証明付きで学ぶ。

## 2. 学習目標
- MST の定義と性質を説明できる
- cut property / cycle property を証明に使える
- Kruskal と Prim を実装し比較できる
- Union-Find と PriorityQueue を適切に組み合わせられる
- グラフ密度によるアルゴリズム選択を説明できる
- MST が唯一である条件や複数存在条件を理解する

## 3. 理論解説
### 1. 安全な辺という考え方
MST 証明の中心は「ある部分解に追加しても最適性を損なわない安全な辺」を見つけることにある。cut property は、任意の cut に対してそれを横切る最小重み辺は何らかの MST に含まれる、と述べる。cycle property は、任意の cycle における最大重み辺は MST に不要である、と述べる。これらは補集合的な見方であり、greedy の正当化に直結する。

### 2. Kruskal と Prim の違い
Kruskal は辺を軽い順に見て、閉路を作らないものを追加する。森をだんだん結合するイメージで、疎グラフや辺リスト主体の入力に相性が良い。Prim はある木を 1 本育てながら、現在の cut をまたぐ最軽量辺を追加する。隣接リスト + PQ との相性が良く、密グラフでは実装によっては有利になる。

### 3. 証明と実装の接続
安全辺の議論が分かっていると、実装上の細部—重複辺、同重み辺、自己ループ—にも落ち着いて対処できる。特に同重み辺が多い場合、MST は複数あり得るが、総コストの最適性は保たれる。実務ではネットワーク冗長設計やクラスタリング前処理で「唯一の木」ではなく「低コスト連結骨格」として使うことが多い。

## 4. 主要アルゴリズム/手法
### 1. Kruskal
辺を昇順ソートし、成分を跨ぐ辺だけ採用する。Union-Find が核。

```text
function kruskal(n, edges):
    sort edges by weight
    dsu = DSU(n)
    total = 0
    mst = []
    for (u, v, w) in edges:
        if dsu.union(u, v):
            mst.append((u, v, w))
            total += w
    return total, mst
```

### 2. Prim
現在の木から外へ出る最軽量辺を優先度付きキューで選ぶ。

```text
function prim(graph, s):
    used = [false] * n
    pq = minHeap([(0, s)])
    total = 0
    while pq not empty:
        (w, v) = pq.pop()
        if used[v]: continue
        used[v] = true
        total += w
        for (to, cost) in graph[v]:
            if not used[to]: pq.push((cost, to))
    return total
```

### 3. Cycle property による辺除去
閉路上の最重量辺は削除候補。MST 検証や second-best MST の導入に使える。

```text
function removeHeaviestOnCycle(cycleEdges):
    return edge with maximum weight
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Kruskal | O(E log E) | O(V) | ソート支配 |
| Prim（binary heap） | O(E log V) | O(V) | 隣接リスト向け |
| Prim（行列実装） | O(V^2) | O(V) | 密グラフ向け |
| MST 検証補助 | 問題依存 | - | cut/cycle property 利用 |

## 6. 実世界での応用例
- 通信ネットワーク・配線コスト最小化
- 単連結骨格抽出、クラスタリング前処理
- 画像セグメンテーションや近傍グラフ要約
- 近似アルゴリズム（TSP 近似など）の構成要素

## 7. 演習問題リスト
- ★★: Kruskal を Union-Find 付きで実装する
- ★★★: Prim を優先度付きキュー付きで実装する
- ★★★: 同重み辺がある場合に MST が複数存在する例を作る
- ★★★★: cut property を用いて Kruskal の正しさを証明する
- ★★★★: 疎グラフ・密グラフで Kruskal/Prim の性能を比較する
- ★★★★★: second-best MST のアイデアを調べて実装方針をまとめる

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, MST chapter
- Kleinberg & Tardos, *Algorithm Design*, greedy graph algorithms
- cp-algorithms on Kruskal and Prim
- Lecture notes on cut and cycle properties
