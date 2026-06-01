# 22: 乱択アルゴリズム

## 1. モジュールタイトルと概要
乱択アルゴリズムは adversarial input を避け、期待性能や高確率保証を得るための強力な武器である。本モジュールでは期待値解析、Randomized QuickSort、Skip List、Bloom Filter を通じて、確率的設計を実務に持ち込む視点を学ぶ。

## 2. 学習目標
- 期待値・分散・高確率保証を区別できる
- Randomized QuickSort の期待 O(n log n) を説明できる
- Skip List のレベル設計と期待高さを理解できる
- Bloom Filter の偽陽性率を見積もれる
- 乱択が adversarial input をどう緩和するか説明できる
- 確率的データ構造のユースケースを判断できる

## 3. 理論解説
### 1. 乱択の役割
入力が最悪ケースを誘発しうるとき、アルゴリズム側に乱数を入れることで、平均的に悪くない状況を自ら作り出せる。解析では入力に対する平均ではなく、アルゴリズムの乱択に関する期待値を取ることが多い。これは adversarial client を想定する実務でも重要な考え方である。

### 2. Randomized QuickSort
pivot をランダム選択すると、どの固定入力に対しても期待 O(n log n) が得られる。解析は、各要素対が比較される確率が距離に反比例することを使う。期待値保証は強いが、最悪ケースがゼロになるわけではない点に注意する。

### 3. Skip List と Bloom Filter
Skip List は確率的に多段リンクを張ることで、期待 O(log n) の探索・更新を実現する。Bloom Filter は複数ハッシュで集合所属を近似判定し、偽陽性はあるが偽陰性はない。どちらも「完全性を少し緩めて性能を得る」設計であり、プロダクト要件との整合が重要である。

## 4. 主要アルゴリズム/手法
### 1. Randomized QuickSort
pivot を乱択することで偏った入力でも期待性能を保つ。

```text
function randomizedQuickSort(a, l, r):
    if l >= r: return
    p = random(l, r)
    swap(a[p], a[r])
    q = partition(a, l, r)
    randomizedQuickSort(a, l, q-1)
    randomizedQuickSort(a, q+1, r)
```

### 2. Skip List search
上位レベルから右へ進み、進めなくなったら下へ降りる。

```text
function search(x):
    cur = head
    for level from maxLevel down to 0:
        while cur.next[level] != null and cur.next[level].key < x:
            cur = cur.next[level]
    cur = cur.next[0]
    return cur != null and cur.key == x
```

### 3. Bloom Filter
k 個のハッシュ位置を立てる。照会時に全ビットが立っていれば「たぶん含む」。

```text
function add(x):
    for h in hashes:
        bit[h(x) mod m] = 1

function mightContain(x):
    for h in hashes:
        if bit[h(x) mod m] == 0: return false
    return true
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Randomized QuickSort（期待） | O(n log n) | O(log n) | 最悪 O(n^2) |
| Skip List search/insert/delete（期待） | O(log n) | O(n) | 乱択レベル依存 |
| Bloom Filter add/query | O(k) | O(m) | k はハッシュ数 |
| 偽陽性率 | 約 (1 - e^{-kn/m})^k | - | パラメータ設計指標 |

## 6. 実世界での応用例
- 大規模キャッシュ前段での membership check
- 検索エンジン・DB での重複回避や存在判定
- ロック競合を避ける軽量 ordered structure
- ランダム化ロードバランシングや sampling

## 7. 演習問題リスト
- ★★★: Randomized QuickSort を実装し固定 pivot 版と比較する
- ★★★: Skip List を実装する
- ★★★★: Bloom Filter の偽陽性率を実測する
- ★★★★: 期待値解析と最悪ケース保証の違いを例で説明する
- ★★★★★: k, m, n を変えたときの Bloom Filter 挙動を数式と実験で比較する
- ★★★★★: 実運用で乱択を導入する際の seed・再現性・テスト方針を整理する

## 8. 参考文献・推薦リソース
- Motwani and Raghavan, *Randomized Algorithms*
- Pugh, Skip Lists paper
- Broder and Mitzenmacher, Bloom Filter survey
- CLRS randomized algorithms chapter
