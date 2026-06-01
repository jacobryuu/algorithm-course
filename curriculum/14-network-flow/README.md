# 14: ネットワークフロー

## 1. モジュールタイトルと概要
ネットワークフローは資源割当・マッチング・経路容量設計に広く使われる、アルゴリズム理論の中核トピックである。本モジュールではフロー保存則、残余グラフ、増加路、Max-Flow Min-Cut 定理を学び、Ford-Fulkerson と Edmonds-Karp の計算量差を理解する。

## 2. 学習目標
- フロー値・容量制約・保存則を説明できる
- 残余グラフの意味を理解し実装できる
- Ford-Fulkerson と Edmonds-Karp の違いを説明できる
- Max-Flow Min-Cut 定理の直感と証明骨子を説明できる
- 二部マッチングや容量制約割当へ変換できる
- 逆辺更新やボトルネック計算の実装を安全に行える

## 3. 理論解説
### 1. 残余グラフの考え方
フローは一度流したら固定ではなく、後から「戻す」必要がある。この柔軟性を表すのが残余グラフで、順方向には未使用容量、逆方向には取り消し可能量を持たせる。増加路を見つけてボトルネック分だけ流す処理を繰り返すと、局所改善から大域最適へ到達できる。

### 2. Max-Flow Min-Cut 定理
任意のフロー値は任意の s-t cut 容量以下である（弱双対）。一方、増加路が存在しなくなったとき、残余グラフで s から到達可能な集合 S をとると、その cut `(S, V\S)` の容量は現在のフロー値に等しい。これにより最大フロー値と最小 cut 容量が一致する。定理の力は、最適性証明と応用問題への還元の両方を支える点にある。

### 3. アルゴリズムの違い
Ford-Fulkerson は増加路選択戦略を固定しない一般形であり、整数容量なら停止するが、最悪計算量は選択次第で不安定である。Edmonds-Karp は BFS で最短辺数の増加路を選ぶことで、各辺がクリティカルになる回数を抑え、`O(VE^2)` を保証する。Dinic 以降の高速化を学ぶ前段として重要である。

## 4. 主要アルゴリズム/手法
### 1. Ford-Fulkerson
残余グラフで増加路を見つけ、ボトルネック容量だけフローを増やす。

```text
function maxFlow(graph, s, t):
    flow = 0
    while exists augmenting path P in residual graph:
        f = min residual capacity on P
        augment P by f
        flow = flow + f
    return flow
```

### 2. Edmonds-Karp
増加路探索に BFS を使うことで、辺数最短の道を繰り返し選ぶ。

```text
function edmondsKarp(graph, s, t):
    flow = 0
    while bfs finds parent path from s to t:
        f = bottleneck(parent)
        applyAugment(parent, f)
        flow += f
    return flow
```

### 3. 二部マッチングへの変換
左集合から右集合へ容量 1 辺を張り、source/sink を追加して max-flow として解く。

```text
function buildBipartiteFlow(L, R, edges):
    connect source -> each l with cap 1
    connect each (l, r) with cap 1
    connect each r -> sink with cap 1
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Ford-Fulkerson（整数容量） | O(E * maxflow) の上界感 | O(V+E) | 増加路選択依存 |
| Edmonds-Karp | O(VE^2) | O(V+E) | BFS ベース |
| 二部最大マッチング（flow 化） | flow 実装に依存 | O(V+E) | 一般変換で解ける |
| cut 復元 | O(V+E) | O(V) | 残余グラフ探索 |

## 6. 実世界での応用例
- 帯域割当、配送容量設計、サプライチェーン
- 二部マッチング、人員/タスク割当
- 画像分割、min-cut ベース最適化
- 広告配信や推薦候補の容量制約付き割当

## 7. 演習問題リスト
- ★★: Edmonds-Karp を実装し最大フロー値を求める
- ★★★: 残余グラフから最小 cut を復元する
- ★★★: 二部マッチングを max-flow に変換して解く
- ★★★★: Ford-Fulkerson が増加路選択次第で遅くなる例を考える
- ★★★★: 複数 source/sink を単一 source/sink へ変換する
- ★★★★★: Max-Flow Min-Cut 定理の証明スケッチを自分の言葉でまとめる

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, max flow chapter
- Kleinberg & Tardos, *Algorithm Design*, network flow chapter
- Ahuja, Magnanti, Orlin, *Network Flows*
- cp-algorithms on Edmonds-Karp and flow modeling patterns
