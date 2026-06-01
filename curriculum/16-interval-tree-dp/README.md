# 16: 区間DP・木DP

## 1. モジュールタイトルと概要
このモジュールでは、線形順序上の区間を状態に取る区間 DP と、木構造上で親子関係を活かす木 DP を扱う。Matrix Chain Multiplication、Weighted Interval Scheduling、木上最大独立集合などを通じて、構造に応じた状態分解の作法を身につける。

## 2. 学習目標
- 区間 DP の状態設計と分割点列挙を理解する
- Matrix Chain の遷移を導出できる
- Weighted Interval Scheduling を DP + 二分探索で解ける
- 木 DP における親子依存と再帰順序を設計できる
- 部分構造に応じた状態圧縮・メモ化を使い分けられる
- 区間/木という構造差が DP 設計へ与える影響を説明できる

## 3. 理論解説
### 1. 区間 DP
区間 DP では `dp[l][r]` を「区間 [l, r] を最適に処理した値」とすることが多い。遷移は多くの場合、どこで最後の操作を行うか、どこで区間を分割するか、を全探索する形になる。Matrix Chain Multiplication では最後に掛け合わせる位置 k を選ぶことで `dp[l][r] = min(dp[l][k] + dp[k][r] + cost)` が得られる。

### 2. Weighted Interval Scheduling
区間スケジューリングの重み付き版は greedily には解けず、各仕事 i に対して「i を採る/採らない」の DP になる。開始時刻順または終了時刻順に並べ、競合しない直前ジョブを二分探索で求めると `dp[i] = max(dp[i-1], value[i] + dp[p(i)])` と書ける。これは「区間同士の両立関係」を DP に埋め込む典型例である。

### 3. 木 DP
木では閉路がないため、親を固定すると各部分木が独立になる。`dp[v][state]` を「頂点 v の部分木に対する最適値」と定義すれば、子から親へ集約できる。最大独立集合、部分木サイズ、rerooting DP など、多くの問題がこの枠組みに収まる。

## 4. 主要アルゴリズム/手法
### 1. Matrix Chain Multiplication
掛け算順序による計算コスト最小化。区間 DP の古典例。

```text
for len in range(2, n+1):
    for l in range(0, n-len+1):
        r = l + len
        dp[l][r] = INF
        for k in range(l+1, r):
            dp[l][r] = min(dp[l][r], dp[l][k] + dp[k][r] + dim[l]*dim[k]*dim[r])
```

### 2. Weighted Interval Scheduling
終了時刻順に並べ、競合しない直前ジョブ p(i) を二分探索で求める。

```text
sort jobs by end
for i in range(1, n+1):
    dp[i] = max(dp[i-1], value[i] + dp[p(i)])
```

### 3. 木上最大独立集合
頂点を選ぶ/選ばないの 2 状態を持つ。選ぶなら子は選べない。

```text
function dfs(v, p):
    dp[v][1] = weight[v]
    dp[v][0] = 0
    for to in tree[v]:
        if to == p: continue
        dfs(to, v)
        dp[v][0] += max(dp[to][0], dp[to][1])
        dp[v][1] += dp[to][0]
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Matrix Chain | O(n^3) | O(n^2) | 分割点全探索 |
| Weighted Interval Scheduling | O(n log n) | O(n) | ソート + 二分探索 + DP |
| 木 DP | O(n * states) | O(n * states) | 各辺/頂点を一定回数訪問 |
| Rerooting 拡張 | O(n) | O(n) | 設計次第で全根化可能 |

## 6. 実世界での応用例
- クエリ最適化における結合順序選択
- スケジューリング、広告配信、予約最適化
- 組織木・ファイルツリー・依存木上の集約最適化
- 区間構造を持つ式変形やパース最適化

## 7. 演習問題リスト
- ★★★: Matrix Chain Multiplication を区間 DP で実装する
- ★★★: Weighted Interval Scheduling を実装する
- ★★★★: 木上最大独立集合を実装する
- ★★★★: 区間 DP で括弧付け復元まで行う
- ★★★★: 木 DP を反復 DFS へ書き換える
- ★★★★★: rerooting DP を用いて各頂点を根にした答えを求める

## 8. 参考文献・推薦リソース
- CLRS, dynamic programming and interval scheduling sections
- Kleinberg & Tardos, weighted interval scheduling
- AtCoder Educational DP Contest materials (L, P, V etc.)
- Tree DP and rerooting lecture notes
