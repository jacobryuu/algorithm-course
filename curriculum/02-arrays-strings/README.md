# 02: 配列・文字列

## 1. モジュールタイトルと概要
配列と文字列は最も基本的でありながら、実務のパフォーマンス問題・境界バグ・状態管理の難しさが凝縮された題材でもある。本モジュールでは contiguous memory の性質、部分配列に対する不変条件の立て方、Two Pointers・Sliding Window・Prefix Sum の設計原理を整理し、高頻度な面接問題を越えて本番コードに耐える実装力へと引き上げる。

## 2. 学習目標
- 配列アクセスの局所性とキャッシュ効率を踏まえて実装を評価できる
- 左右ポインタが維持すべき不変条件を明文化できる
- 固定長・可変長 Sliding Window を使い分けられる
- Prefix Sum / Difference Array による前処理の価値を説明できる
- 文字列問題を配列問題として再定式化できる
- オフバイワン、境界条件、空配列処理をレビュー観点として体系化できる
- 線形時間化の典型パターンをコードテンプレートとして再利用できる

## 3. 理論解説
### 1. 配列処理の本質は「区間の意味付け」にある
配列アルゴリズムの多くは、添字区間 `[l, r)` をどう解釈するかに尽きる。Two Pointers では「現在検討中の候補区間」、Sliding Window では「条件を満たす最大または最小の連続区間」、Prefix Sum では「0 から i までの集約値」という意味を割り当てる。シニアエンジニアに求められるのは、単に解けることではなく、その区間表現がなぜ正しいかをループ不変条件として記述できることである。

### 2. Two Pointers と Sliding Window の違い
Two Pointers は一般に、入力がソート済みである、あるいは左右から削れる単調性がある場合に有効である。一方 Sliding Window は、右端を伸ばして違反したら左端を縮めるという「条件の回復」が可能なときに機能する。すなわち、条件がウィンドウ拡張に対して単調に悪化し、縮小で回復できる必要がある。この単調性がない問題に Sliding Window を無理に適用すると誤答や O(n^2) 化を招く。

### 3. Prefix Sum は計算量だけでなく責務分離の技法でもある
Prefix Sum は `range(l, r) = pref[r] - pref[l]` により区間集約を O(1) にするが、重要なのは「問い合わせ」と「前処理」を分離する点である。監視データ、ログ、時間窓集計でも同じ構造が現れる。差分配列や 2D Prefix Sum に拡張すると、複数回更新・大量クエリの設計にも応用できる。実務では、可変更新が多いなら BIT/Segment Tree に移行すべきかという判断軸も併せて持つ必要がある。

## 4. 主要アルゴリズム/手法
### 1. Two Pointers による二数和（ソート済み）
左端を増やすと和が増え、右端を減らすと和が減るという単調性を利用する。各要素は高々 1 回しかスキップされないため O(n) で解ける。

```text
function hasPair(sortedA, target):
    l = 0
    r = len(sortedA) - 1
    while l < r:
        s = sortedA[l] + sortedA[r]
        if s == target: return true
        if s < target: l = l + 1
        else: r = r - 1
    return false
```

### 2. 可変長 Sliding Window
右端を進めながら状態を更新し、制約違反時に左端を縮めて回復する。各ポインタが単調増加するため全体は線形時間になる。

```text
function longestWindow(a, limit):
    l = 0
    state = emptyState()
    best = 0
    for r in range(0, len(a)):
        add(state, a[r])
        while violates(state, limit):
            remove(state, a[l])
            l = l + 1
        best = max(best, r - l + 1)
    return best
```

### 3. Prefix Sum による区間和
前処理 O(n) により大量の区間問い合わせを O(1) 化する。inclusive/exclusive の定義を統一することがバグ防止の要点。

```text
function buildPrefix(a):
    pref = array(len(a) + 1, 0)
    for i in range(0, len(a)):
        pref[i + 1] = pref[i] + a[i]
    return pref

function rangeSum(pref, l, r):
    return pref[r] - pref[l]
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| 配列ランダムアクセス | O(1) | O(1) | 添字計算で直接参照 |
| Two Pointers | O(n) | O(1) | 左右ポインタが単調進行 |
| Sliding Window | O(n) | O(σ)〜O(n) | 状態管理に応じて空間変動 |
| Prefix Sum 構築 | O(n) | O(n) | 前処理 |
| Prefix Sum 区間問い合わせ | O(1) | O(1) | pref[r]-pref[l] |

## 6. 実世界での応用例
- イベントログから連続異常区間を抽出するストリーム処理
- 検索クエリ列やクリック列に対する最長条件一致区間の分析
- BI/分析基盤における時間窓集計の前処理
- テキスト処理での部分文字列検出、頻度解析、近傍比較

## 7. 演習問題リスト
- ★★: ソート済み配列に対して target を作る二数和問題を O(n) で解く
- ★★★: 重複を含まない最長部分文字列を Sliding Window で実装する
- ★★★: Prefix Sum を使って和が k となる部分配列数を数える
- ★★★★: 最短長さで和が少なくとも S となる部分配列を求める
- ★★★★: 2D Prefix Sum で長方形領域の和を高速計算する
- ★★★★★: Window 条件が単調でない問題を一つ挙げ、なぜ通常の Sliding Window では解けないか説明する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, arrays and prefix sums related chapters
- Jon Kleinberg, Éva Tardos, *Algorithm Design*, chapter on two-pointer style greedy scans
- Competitive Programmer’s Handbook, prefix sums and sliding window sections
- Google Engineering practices on boundary handling and loop invariants
