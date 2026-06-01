# 05: 再帰・分割統治

## 1. モジュールタイトルと概要
再帰と分割統治は、問題を自己相似な部分問題へ還元して解くための最重要パラダイムである。本モジュールでは、帰納法による正しさ証明、分割戦略と結合コストの設計、Merge Sort・Quick Sort・Binary Search 応用を通じて、実装・証明・性能解析を一体で学ぶ。

## 2. 学習目標
- 再帰関数の停止条件と帰納的正しさを説明できる
- 分割統治アルゴリズムを漸化式へ落として解析できる
- Merge Sort と Quick Sort の長所短所を比較できる
- Binary Search を単なる値探索でなく条件探索に拡張できる
- partition の不変条件を使ってバグなく実装できる
- 最悪計算量・期待計算量・安定性の違いをレビュー観点として持てる

## 3. 理論解説
### 1. 再帰は「仮定を使って自分を証明する」技法
再帰アルゴリズムの正しさは、通常、入力サイズに関する数学的帰納法で示す。基底ケースが正しいこと、サイズの小さい部分問題が正しく解けると仮定したときに、元の問題の解が正しく構成できることを示せばよい。実装では停止条件漏れがバグの主要因であり、仕様に対する最小入力を必ず明文化する必要がある。

### 2. 分割・統治・結合のバランス
分割統治は「どう分けるか」だけでなく「どう結合するか」で難易度が変わる。Merge Sort は分割が簡単で結合に O(n) かかる一方、Quick Sort は partition が鍵になる。部分問題が独立なら並列化余地が大きく、キャッシュ局所性や外部メモリ効率まで含めて議論すると、実務的な設計判断に繋がる。

### 3. Binary Search は単調述語探索である
Binary Search は配列の値検索よりも、`P(x)` が偽から真へ切り替わる境界を探す一般手法として理解すべきである。これにより、最小実現可能コスト、最大許容負荷、整数/実数パラメータ最適化など多様な問題に応用できる。重要なのは、探索空間・不変条件・ループ終了条件を厳密に固定することだ。

## 4. 主要アルゴリズム/手法
### 1. Merge Sort
安定な O(n log n) ソート。分割は単純、結合は 2 本の走査ポインタで行う。外部ソートや並列ソートの基礎にもなる。

```text
function mergeSort(a, l, r):
    if r - l <= 1: return
    m = (l + r) // 2
    mergeSort(a, l, m)
    mergeSort(a, m, r)
    merge(a, l, m, r)
```

### 2. Quick Sort の partition
pivot 未満と以上に分ける。in-place かつ平均 O(n log n) だが、pivot 選択が悪いと最悪 O(n^2) になる。

```text
function quickSort(a, l, r):
    if l >= r: return
    p = partition(a, l, r)
    quickSort(a, l, p - 1)
    quickSort(a, p + 1, r)
```

### 3. 単調述語に対する Binary Search
値そのものではなく「条件を満たす最小 x」を求める。設計時には `ok` と `ng` の意味を明確にする。

```text
function firstTrue(lo, hi, predicate):
    while lo < hi:
        mid = lo + (hi - lo) // 2
        if predicate(mid):
            hi = mid
        else:
            lo = mid + 1
    return lo
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Merge Sort | O(n log n) | O(n) | 安定ソート |
| Quick Sort（平均） | O(n log n) | O(log n) | 再帰スタック込み |
| Quick Sort（最悪） | O(n^2) | O(n) | 偏った partition |
| Binary Search | O(log n) | O(1) | 単調述語探索にも適用 |
| Divide and Conquer parallelism | 理論上高い | - | 独立部分問題なら分散しやすい |

## 6. 実世界での応用例
- 大規模データの外部ソート・マージ処理
- 検索インデックス構築時のソート基盤
- 閾値探索、容量設計、レート制限のパラメータ調整
- 並列処理フレームワークにおける task splitting

## 7. 演習問題リスト
- ★★: 再帰で配列の最大値を求め、停止条件を説明する
- ★★★: Merge Sort を実装し安定性を確認する
- ★★★: Binary Search を lower_bound/upper_bound 形式で実装する
- ★★★★: Quick Sort の pivot 戦略を変えて性能差を測定する
- ★★★★: ある能力値 x が条件を満たす最小値を求める parametric search を設計する
- ★★★★★: closest pair of points など古典的分割統治問題を実装し、結合部のアイデアを説明する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, divide-and-conquer chapters
- Jon Kleinberg, Éva Tardos, *Algorithm Design*, recurrence and divide-and-conquer sections
- Bentley, *Programming Pearls*, binary search pitfalls
- Sedgewick’s analyses of quicksort and partition schemes
