# 19: Segment Tree / BIT

## 1. モジュールタイトルと概要
Range Query を高速に処理するには、前処理のみでは足りず、更新と問い合わせを両立するデータ構造が必要になる。本モジュールでは Fenwick Tree（BIT）と Segment Tree を、モノイド・区間分割・遅延伝播の観点から学ぶ。

## 2. 学習目標
- Range Query の設計課題を理解する
- Fenwick Tree の bit trick を説明できる
- Segment Tree を再帰/反復で実装できる
- Lazy Propagation の意味と必要性を理解する
- 和・最小値・最大値・区間更新などへ一般化できる
- Prefix Sum との差分を説明し適切に選択できる

## 3. 理論解説
### 1. Prefix Sum の限界から始める
Prefix Sum は静的配列には強いが、更新が入ると O(n) 再構築が必要になる。BIT と Segment Tree はこの弱点を補い、点更新や区間更新を対数時間で扱う。選択基準は、必要な演算が可逆か、結合則を持つか、範囲更新があるかなどで決まる。

### 2. Fenwick Tree
Fenwick Tree は index の最下位ビットを利用して prefix 集約を管理する。`i += i & -i`、`i -= i & -i` の bit trick により、各要素が属する部分区間を暗黙に表現する。実装が短く定数因子も小さいため、和・可逆演算の区間問い合わせでは非常に実用的である。

### 3. Segment Tree と Lazy Propagation
Segment Tree は区間を二分し、ノードに集約値を持たせる。より一般的な演算に対応できるが、範囲更新を愚直に下ろすと O(n) になる。Lazy Propagation は「まだ子へ伝えていない更新」を保持し、必要時にだけ反映することで対数時間を維持する。これは deferred work の代表例でもある。

## 4. 主要アルゴリズム/手法
### 1. Fenwick Tree 点更新・prefix 和
インデックスの最下位ビットを使って関連ノードへ伝播する。

```text
function add(i, delta):
    while i <= n:
        bit[i] += delta
        i += i & -i

function sum(i):
    res = 0
    while i > 0:
        res += bit[i]
        i -= i & -i
    return res
```

### 2. Segment Tree 区間問い合わせ
完全二分木上で必要なノードだけを辿る。

```text
function query(node, nl, nr, ql, qr):
    if qr <= nl or nr <= ql: return IDENTITY
    if ql <= nl and nr <= qr: return tree[node]
    mid = (nl + nr) // 2
    return merge(query(left), query(right))
```

### 3. Lazy Propagation
範囲更新をノードに保留し、子が必要になったときだけ push する。

```text
function push(node):
    apply lazy[node] to children
    clear lazy[node]
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| BIT 点更新 / prefix 和 | O(log n) | O(n) | 実装が軽量 |
| BIT 区間和 | O(log n) | O(n) | prefix 差分で算出 |
| Segment Tree 点更新 / 区間クエリ | O(log n) | O(n) | 一般演算に対応 |
| Lazy 範囲更新 | O(log n) | O(n) | 遅延伝播あり |
| 構築 | O(n) | O(n) | 初期配列から |

## 6. 実世界での応用例
- ランキング、頻度分布、オンライン集計
- 時系列メトリクスへの範囲更新・区間集約
- ゲーム/シミュレーションでの区間バフ管理
- 分析クエリのオンライン処理

## 7. 演習問題リスト
- ★★★: Fenwick Tree を実装し区間和を求める
- ★★★: Segment Tree で区間最小値を扱う
- ★★★★: Lazy Propagation 付き range add / range sum を実装する
- ★★★★: BIT と Segment Tree の定数因子差を計測する
- ★★★★★: 座標圧縮と組み合わせて inversion count を解く
- ★★★★★: モノイドの観点から Segment Tree の汎用化を設計する

## 8. 参考文献・推薦リソース
- cp-algorithms on Fenwick Tree and Segment Tree
- AtCoder Library documentation
- CLRS-inspired range query notes
- Engineering posts on streaming aggregates and online analytics
