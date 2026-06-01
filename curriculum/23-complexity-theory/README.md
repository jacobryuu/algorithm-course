# 23: 計算複雑性理論

## 1. モジュールタイトルと概要
計算複雑性理論は「速く解けるとは何か」「なぜ難しいのか」を理解するための理論基盤である。本モジュールでは P・NP・NP 完全、Cook-Levin 定理、還元、NP-hardness 証明、近似アルゴリズムの考え方を扱い、難しさの地図を獲得する。

## 2. 学習目標
- P・NP・NP-hard・NP-complete を厳密に説明できる
- 検証可能性と探索可能性の違いを理解できる
- Cook-Levin 定理の意味を説明できる
- 多項式時間還元を構成できる
- NP 完全性証明の定型手順を使える
- 近似アルゴリズムの保証率を説明できる

## 3. 理論解説
### 1. P と NP
P は決定問題で多項式時間アルゴリズムが存在するクラス、NP は「yes インスタンスに対し多項式長証明を多項式時間で検証できる」クラスである。重要なのは、NP が「解く」のではなく「検証できる」問題群だという点だ。最適化問題をそのまま論じる前に、まず対応する決定版へ落とす習慣を持つ必要がある。

### 2. Cook-Levin 定理
Cook-Levin は SAT が NP 完全であることを示す。任意の NP 問題に対し、その nondeterministic TM の多項式時間計算履歴が存在するかをブール式で表現できる、というのが核心である。これにより SAT を起点として countless な NP 完全性証明が連鎖する。実務的には「ある問題が SAT 並みに難しい」と言うための第一原理である。

### 3. 還元と NP 完全性証明
問題 A を問題 B に多項式時間還元するとは、A の任意インスタンスを B のインスタンスへ変換し、答えが保存されることを意味する。B が多項式時間で解ければ A も解ける。したがって、既知の NP 完全問題から対象問題へ還元できれば、対象問題の難しさが示せる。証明ではインスタンス変換、正当性の双方向、サイズ増大が多項式であることを明記する。

### 4. 近似アルゴリズム
NP 困難問題では厳密最適解を諦め、近似比つきアルゴリズムを設計する。例えば Vertex Cover の 2 近似や Set Cover の `H_n` 近似は古典的結果である。理論は「どこまで近似できるか」の境界も示し、プロダクトでの妥協設計に強い指針を与える。

## 4. 主要アルゴリズム/手法
### 1. 多項式時間検証器
NP の定義に基づく verifier。証明書を与えられたら高速に yes/no を判定する。

```text
function verify(instance, certificate):
    check certificate format
    simulate claimed solution
    return all constraints satisfied
```

### 2. NP 完全性証明テンプレート
1) NP 属すること 2) 既知 NP 完全問題からの還元 3) 正当性証明、の三段階で進める。

```text
function proveNpc(target):
    show verifier(target) in polynomial time
    choose known NP-complete source
    define reduction f(sourceInstance) -> targetInstance
    prove yes iff yes
    bound size blow-up by polynomial
```

### 3. Set Cover Greedy Approximation
未被覆要素を最も多く覆う集合を反復選択する。近似解析の代表例。

```text
U = all elements
while U not empty:
    choose set S maximizing |S ∩ U|
    take S
    U = U \ S
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| SAT verifier | 多項式時間 | 多項式空間 | NP の代表 |
| 還元構成 | 多項式時間 | 問題依存 | サイズ増大を抑える |
| Set Cover Greedy | O(mn) 〜 実装依存 | O(m+n) | H_n 近似 |
| Cook-Levin 変換 | 理論的に多項式 | 大きい定数 | 証明目的 |

## 6. 実世界での応用例
- 仕様策定時に「厳密最適化は難しい」ことを説明する根拠
- 最適化問題に対する近似・ヒューリスティクス選定
- SAT/SMT ソルバ利用の理論背景
- 組合せ最適化の限界理解による現実的アーキテクチャ判断

## 7. 演習問題リスト
- ★★★: P, NP, NP-hard, NP-complete の定義を例付きで整理する
- ★★★: Hamiltonian Cycle の決定版を verifier 観点で説明する
- ★★★★: 3-SAT から別問題への還元を一つ書く
- ★★★★: Vertex Cover の 2 近似アルゴリズムを実装する
- ★★★★★: Cook-Levin 定理の証明骨子を自分の言葉でまとめる
- ★★★★★: 実務の最適化問題を一つ選び、厳密解・近似解・ヒューリスティクスの選択肢を比較する

## 8. 参考文献・推薦リソース
- Sipser, *Introduction to the Theory of Computation*
- Arora and Barak, *Computational Complexity*
- Garey and Johnson, *Computers and Intractability*
- Vazirani, *Approximation Algorithms*
