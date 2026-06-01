# 18: DP最適化

## 1. モジュールタイトルと概要
基本 DP を設計できるようになった次の段階は、遷移のボトルネックを削ることである。本モジュールでは Divide and Conquer Optimization、Convex Hull Trick を中心に、最適化が適用できる条件を理論とともに学ぶ。

## 2. 学習目標
- DP 最適化の必要条件を見抜ける
- 四角不等式・monotone opt の意味を理解できる
- Divide and Conquer Optimization を実装できる
- Convex Hull Trick の幾何学的直感を説明できる
- Li Chao Tree との関係を理解できる
- 最適化前後の計算量差を説明できる

## 3. 理論解説
### 1. 最適化は条件付きでしか使えない
`dp[i] = min_j (dp[j] + cost(j, i))` のような遷移があっても、ただちに高速化できるわけではない。Divide and Conquer Optimization には最適分割点が単調に増える性質が必要であり、これはしばしば quadrangle inequality や Monge 配列と結びつく。条件を確認せずに適用すると壊れやすい。

### 2. Divide and Conquer Optimization
ある区間 `[l, r]` の最適解を計算するとき、最適分割点が `[optL, optR]` にあると分かれば、中点の最適分割点を求めて左右へ再帰できる。これにより `O(kn^2)` 型 DP が `O(kn log n)` あるいは `O(kn)` に近づくことがある。

### 3. Convex Hull Trick
遷移式が `dp[i] = min_j (m_j x_i + b_j)` の形に整理できれば、直線集合へのクエリとして扱える。傾き追加順序やクエリ x の単調性があるなら deque で高速化でき、一般には Li Chao Tree や動的 hull が使える。ここでは式変形能力が最重要である。

## 4. 主要アルゴリズム/手法
### 1. Divide and Conquer Optimization
dp の 1 行を、最適分割点の単調性を使って高速に計算する。

```text
function compute(row, l, r, optL, optR):
    if l > r: return
    mid = (l + r) // 2
    bestOpt = -1
    dp[row][mid] = INF
    for k in range(optL, min(mid, optR) + 1):
        candidate = dp[row-1][k] + cost(k, mid)
        if candidate < dp[row][mid]:
            dp[row][mid] = candidate
            bestOpt = k
    compute(row, l, mid-1, optL, bestOpt)
    compute(row, mid+1, r, bestOpt, optR)
```

### 2. Monotone CHT
傾き追加順とクエリ順が単調な場合、deque で直線集合を管理する。

```text
function addLine(m, b):
    while hull has at least 2 lines and bad(last2, last1, newLine):
        pop back
    push back newLine

function query(x):
    while hull has at least 2 lines and value(front, x) >= value(second, x):
        pop front
    return value(front, x)
```

### 3. Li Chao Tree（概念）
x 領域に対して直線を分割統治的に管理し、一般クエリへ拡張する。

```text
function insert(node, l, r, line):
    mid = (l + r) // 2
    keep lower line at mid in node
    recurse with worse line into side where it may win
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Divide and Conquer Opt | O(kn log n) 〜 O(kn) | O(kn) | 条件成立時 |
| Monotone CHT | O(n) | O(n) | 追加/クエリ単調時 |
| Li Chao Tree | O(log C) per op | O(number of nodes) | 座標範囲 C 依存 |
| 素朴遷移 | O(kn^2) | O(kn) | 比較対象 |

## 6. 実世界での応用例
- 分割コスト最小化、区間分割最適化
- 金融・物流・広告最適化での線形コスト遷移
- 高性能 DP を要求する競技・実務のハイブリッド問題
- 大規模バッチ最適化の性能改善

## 7. 演習問題リスト
- ★★★: 適用条件付きの Divide and Conquer Optimization を実装する
- ★★★★: CHT で線形関数最小値クエリを処理する
- ★★★★: 素朴 O(n^2) DP を最適化版と比較計測する
- ★★★★★: Monge 性や最適分割点単調性の意味を例で説明する
- ★★★★★: Li Chao Tree を実装し、一般順序のクエリを処理する
- ★★★★★: 式変形から CHT 適用可否を判断するレポートを書く

## 8. 参考文献・推薦リソース
- Competitive Programming 4 / cp-algorithms on DP optimizations
- Aliens trick, divide-and-conquer DP, and CHT editorials
- Research notes on Monge arrays and SMAWK-related ideas
- Advanced contest and systems optimization lectures
