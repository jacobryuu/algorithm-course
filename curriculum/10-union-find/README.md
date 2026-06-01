# 10: Union-Find（Disjoint Set）

## 1. モジュールタイトルと概要
Union-Find は互いに素な集合族を効率よく管理するためのデータ構造であり、連結性判定、クラスタリング、オフライン問い合わせ処理で極めて重要である。本モジュールでは親配列表現、経路圧縮、union by rank/size、逆アッカーマン時間の直感を押さえ、実装と応用を結びつける。

## 2. 学習目標
- Disjoint Set の抽象と代表元の意味を説明できる
- path compression と union by rank/size を実装できる
- なぜ実務上ほぼ定数時間とみなせるか説明できる
- 連結成分管理や Kruskal に適用できる
- オフライン動的連結性やクラスタリング問題へ応用できる
- 配列ベース実装のシンプルさと制約を理解する

## 3. 理論解説
### 1. 集合の代表元による管理
Union-Find は各集合を根付き木で表し、根が代表元となる。`find(x)` は代表元を返し、`union(x, y)` は 2 集合を統合する。ポイントは、集合要素の順序や内部構造に興味がなく、「同じ集合かどうか」だけを高速に知りたい場面に最適化されていることだ。

### 2. 経路圧縮と union by rank
経路圧縮は `find` 中に辿ったノードを直接根へ繋ぎ替える。一方 union by rank/size は小さい木を大きい木の下にぶら下げる。両者を併用すると、m 回の操作列全体で `O(m α(n))` が成立する。`α(n)` は逆アッカーマン関数で、現実的な n では 5 未満であるため、実務上は定数時間とみなせる。

### 3. 応用上の限界
Union-Find は「集合がマージされるだけ」で、分割は苦手である。したがって fully dynamic connectivity には直接使えない。一方で、辺を重み順に追加する Kruskal、オフラインで時間を逆再生する動的連結性、画像の connected-component labeling などでは極めて強い。

## 4. 主要アルゴリズム/手法
### 1. Path Compression Find
再帰または反復で根を見つけ、その帰りがけに親を根へ直接付け替える。

```text
function find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])
    return parent[x]
```

### 2. Union by Rank
浅い木を深い木の下に結合し、高さ増大を抑える。

```text
function union(x, y):
    rx = find(x)
    ry = find(y)
    if rx == ry: return false
    if rank[rx] < rank[ry]: swap(rx, ry)
    parent[ry] = rx
    if rank[rx] == rank[ry]:
        rank[rx] = rank[rx] + 1
    return true
```

### 3. 連結成分カウント
辺追加を処理し、根の種類数を数えることで成分数を求める。

```text
function countComponents(n, edges):
    init parent[i] = i
    components = n
    for (u, v) in edges:
        if union(u, v):
            components = components - 1
    return components
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| find / union（償却） | O(α(n)) | O(n) | 実務上ほぼ定数 |
| find / union（最悪単発） | 理論上対数〜線形 | O(n) | 圧縮前の形状次第 |
| 連結性判定の大量処理 | O(m α(n)) | O(n) | m 操作列全体 |
| 初期化 | O(n) | O(n) | 親配列作成 |

## 6. 実世界での応用例
- Kruskal 法による MST 構築
- クラスタリング、画像ラベリング、ソーシャルグラフの成分管理
- オフライン問い合わせでの connectivity 判定
- アカウント統合や重複グルーピング

## 7. 演習問題リスト
- ★★: Union-Find の基本実装を作る
- ★★★: union by size と union by rank を比較する
- ★★★: 与えられた辺集合から連結成分数を求める
- ★★★★: Kruskal 法に Union-Find を組み込む
- ★★★★: オフラインクエリで connectivity を処理する
- ★★★★★: rollback Union-Find のアイデアを調べ、通常版との違いを説明する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, disjoint set chapter
- Tarjan’s classical analysis of union-find
- cp-algorithms on DSU and offline connectivity
- Competitive Programming resources on rollback DSU
