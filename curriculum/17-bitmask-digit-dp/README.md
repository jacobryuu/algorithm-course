# 17: ビットDP・桁DP

## 1. モジュールタイトルと概要
ビット DP は小さな集合状態をビット集合で表し、桁 DP は数の各桁を上位から制約付きで数え上げる。両者は「状態圧縮」と「prefix 制約管理」の代表例であり、組み合わせ最適化と数え上げの高度な設計パターンを提供する。

## 2. 学習目標
- 集合状態をビットマスクで表現できる
- Held-Karp 型 TSP DP を設計できる
- subset 遷移の計算量を見積もれる
- 桁 DP における tight/started 状態を理解できる
- 条件付き数え上げ問題を桁 DP で解ける
- 状態爆発を避けるための圧縮設計を検討できる

## 3. 理論解説
### 1. ビット DP
要素数が 20 前後までなら、集合を整数のビット列で表せる。`dp[mask][i]` のように「訪問済み集合」と「現在位置」を持てば、巡回セールスマン問題や集合被覆系問題を解ける。設計の鍵は、1 ビット操作を使って遷移を簡潔に表しつつ、`2^n * n` の壁を意識して n の上限を読むことにある。

### 2. 桁 DP
桁 DP では、上位桁から順に数字を決めながら、上限値との差異を `tight` フラグで管理する。先頭 0 をどう扱うか、使用済み数字集合を持つか、合計や余りを状態に入れるかが設計ポイントである。実務的には「条件を満たす ID の数」「禁止パターンを含まない数の個数」などの数え上げに応用できる。

### 3. 計算量の壁を読む
ビット DP も桁 DP も、状態数を正しく見積もることが重要である。ビット DP では `n*2^n`、桁 DP では `digits * tight * leadingZero * additionalState` が基本形。状態数を意識できれば、実装前に feasibility を判断できる。

## 4. 主要アルゴリズム/手法
### 1. Held-Karp TSP
訪問済み集合と終点を状態に持つ古典的 bitmask DP。

```text
dp[1<<s][s] = 0
for mask in all subsets:
    for v in vertices in mask:
        for to not in mask:
            dp[mask | (1<<to)][to] = min(dp[mask | (1<<to)][to], dp[mask][v] + cost[v][to])
```

### 2. subset enumeration
部分集合を効率よく列挙するビットテクニック。

```text
sub = mask
while sub > 0:
    process(sub)
    sub = (sub - 1) & mask
```

### 3. 桁 DP（上限以下の数え上げ）
tight により prefix が上限と一致しているかを管理する。

```text
function dfs(pos, tight, started, state):
    if pos == len(digits): return isValid(state, started)
    limit = digits[pos] if tight else 9
    ans = 0
    for d in range(0, limit+1):
        ans += dfs(pos+1, tight and d==limit, started or d!=0, nextState(state, d, started))
    return ans
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Held-Karp TSP | O(n^2 2^n) | O(n 2^n) | n は小さめ限定 |
| subset 列挙 | O(3^n) まで拡張可 | O(1) | 全 mask に対する submask 列挙 |
| 桁 DP | 桁数 × 状態数 × 10 | 状態数 | 制約次第 |
| ビット演算 | O(1) | O(1) | 実装の定数因子が小さい |

## 6. 実世界での応用例
- 少数都市/少数ノードの巡回最適化
- 権限集合、機能フラグ、組合せ探索
- 制約付き ID 発行数や禁止パターン数え上げ
- セキュリティポリシーや feature combination 最適化

## 7. 演習問題リスト
- ★★★: Held-Karp で小規模 TSP を解く
- ★★★: submask 列挙パターンを実装して検証する
- ★★★★: 桁和が条件を満たす整数の個数を桁 DP で数える
- ★★★★: 重複数字を含まない数の個数を桁 DP で求める
- ★★★★★: 状態圧縮 DP の状態数を事前評価して実装計画を書く
- ★★★★★: bitmask と meet-in-the-middle の境界を比較検討する

## 8. 参考文献・推薦リソース
- CLRS and advanced DP lecture notes
- cp-algorithms on bitmask DP and digit DP
- AtCoder DP/Library practice tasks
- Research and contest editorials for Held-Karp and digit counting
