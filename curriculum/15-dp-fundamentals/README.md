# 15: DP基礎

## 1. モジュールタイトルと概要
動的計画法は「部分問題をどう切るか」と「重複計算をどう消すか」を体系化した方法論である。本モジュールでは最適部分構造・重複部分問題・状態設計・遷移・初期条件の立て方を学び、Memoization と Tabulation の使い分けを身につける。

## 2. 学習目標
- DP の成立条件を最適部分構造と重複部分問題から説明できる
- 状態・遷移・初期条件・答えの位置を設計できる
- Memoization と Tabulation のトレードオフを説明できる
- 配列 DP、文字列 DP、ナップサック型 DP を実装できる
- 遷移順序と dependency graph の関係を理解できる
- 不要状態削減や rolling array による空間最適化を行える

## 3. 理論解説
### 1. DP の本質は状態空間設計
「DP っぽい」と感じるだけでは解けない。まず、部分問題が何を表すかを一意に定義する必要がある。良い状態は、未来の判断に必要十分な情報だけを含み、過去の詳細を忘れてもよい。状態が過剰なら計算量が爆発し、不足なら遷移が書けない。

### 2. Memoization vs Tabulation
Memoization は必要な状態だけ遅延評価するため実装が自然で、探索空間が疎な問題に向く。Tabulation は依存順序を明示しやすく、定数因子が小さく、スタックオーバーフローも避けやすい。シニアエンジニアとしては、どちらが「理解しやすく保守しやすいか」まで含めて選択したい。

### 3. DP 設計のチェックリスト
状態定義、遷移式、初期条件、答えの抽出位置、計算量、復元方法を毎回明示する習慣が重要である。最適化前にまず正しい O(n^2) や O(nW) の解を作り、その後に状態圧縮や高速化を考えると設計が安定する。

## 4. 主要アルゴリズム/手法
### 1. Memoization Fibonacci
最も単純な重複部分問題の例。DP の考え方そのものを示す。

```text
function fib(n):
    if n <= 1: return n
    if memo[n] exists: return memo[n]
    memo[n] = fib(n-1) + fib(n-2)
    return memo[n]
```

### 2. 0/1 Knapsack
典型的な 2 次元 DP。`dp[i][w]` を前 i 個で重さ w 以下の最大価値と定義する。

```text
for i in range(1, n+1):
    for w in range(0, W+1):
        dp[i][w] = dp[i-1][w]
        if w >= weight[i]:
            dp[i][w] = max(dp[i][w], dp[i-1][w-weight[i]] + value[i])
```

### 3. LCS
文字列 DP の基本。prefix 同士の最適解から全体解を組み立てる。

```text
for i in range(1, n+1):
    for j in range(1, m+1):
        if s[i-1] == t[j-1]:
            dp[i][j] = dp[i-1][j-1] + 1
        else:
            dp[i][j] = max(dp[i-1][j], dp[i][j-1])
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Memoized recursion | 状態数 × 遷移数 | 状態数 | 必要状態のみ評価 |
| Tabulation | 状態数 × 遷移数 | 状態数 | 順序を明示 |
| 0/1 Knapsack | O(nW) | O(nW) / O(W) | 容量次元あり |
| LCS | O(nm) | O(nm) | 復元可能 |

## 6. 実世界での応用例
- コスト最適化、在庫配分、予算配分
- 文字列比較、差分、類似度評価
- ワークフロー最適化や段階的意思決定
- コンパイラ最適化や sequence alignment の基礎

## 7. 演習問題リスト
- ★★: Fibonacci を Memoization と Tabulation の両方で実装する
- ★★★: 0/1 Knapsack を実装し、状態定義を説明する
- ★★★: LCS の長さを求め、実際の共通部分列を復元する
- ★★★★: House Robber 型問題を状態設計から解く
- ★★★★: rolling array で空間最適化を行う
- ★★★★★: 新規問題に対して DP かどうか判定し、設計メモを書く

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, dynamic programming chapters
- Kleinberg & Tardos, *Algorithm Design*, dynamic programming
- Jeff Erickson, *Algorithms*, DP chapter
- Competitive Programmer’s Handbook, dynamic programming basics
