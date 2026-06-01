# 06: ハッシュテーブル

## 1. モジュールタイトルと概要
ハッシュテーブルは平均 O(1) アクセスを実現する代表的データ構造であり、システム実装ではキー分散・衝突・リサイズ・キャッシュ挙動・セキュリティの観点が重要になる。本モジュールでは chaining / open addressing、負荷率、再ハッシュ戦略、Rolling Hash までを学び、理論と実装上の落とし穴を繋げる。

## 2. 学習目標
- 良いハッシュ関数の要件と load factor の意味を説明できる
- separate chaining と open addressing を比較できる
- 線形探索・二次探索・double hashing の特性を理解する
- 再ハッシュが償却 O(1) である理由を説明できる
- Rolling Hash による文字列比較を設計できる
- 最悪ケース攻撃や hash flooding を考慮した実装上の注意点を挙げられる

## 3. 理論解説
### 1. 平均 O(1) の前提
ハッシュテーブルの性能は「キーが十分一様に分散する」という仮定に依存する。load factor `α = n/m` が小さく保たれれば、chaining では期待探索長が O(1+α)、open addressing でも期待 probe 数が定数に抑えられる。逆に、悪意あるキーや偏ったハッシュ関数では最悪 O(n) へ退化する。

### 2. 衝突解決戦略
Separate chaining は実装が単純で削除も容易だが、ポインタ追跡によるキャッシュミスが増える。Open addressing は配列局所性が高い一方、削除マーカーやクラスタリング問題を扱う必要がある。特に線形探索では primary clustering が生じやすく、double hashing は分散が改善するが実装複雑性が増す。

### 3. Rolling Hash の理論
文字列 `s[0..n)` に対し、`H(i) = Σ s[k] * p^k mod M` と前計算しておくと、部分文字列ハッシュは O(1) で得られる。衝突確率はゼロではないため、実務では 64-bit overflow hash や複数 mod を組み合わせてリスクを下げる。重要なのは、ハッシュ一致は等価性の十分条件ではなく高確率条件であると認識することだ。

## 4. 主要アルゴリズム/手法
### 1. Separate Chaining HashMap
各バケットにリストまたは木構造を持たせる。負荷率が閾値を超えたら rehash する。

```text
function put(key, value):
    if size + 1 > threshold:
        rehash()
    i = hash(key) mod bucketCount
    for entry in buckets[i]:
        if entry.key == key:
            entry.value = value
            return
    buckets[i].append((key, value))
    size = size + 1
```

### 2. Open Addressing（線形探索）
空スロットまたは対象キーに当たるまで前進する。削除には tombstone 管理が必要。

```text
function findSlot(key):
    i = hash(key) mod m
    while table[i] is OCCUPIED and table[i].key != key:
        i = (i + 1) mod m
    return i
```

### 3. Rolling Hash
Prefix hash と累乗テーブルを持ち、部分文字列比較を O(1) で行う。

```text
function substringHash(pref, pow, l, r, mod):
    return (pref[r] - pref[l] * pow[r - l]) mod mod
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| HashMap 探索（期待） | O(1) | O(n) | 負荷率管理前提 |
| HashMap 探索（最悪） | O(n) | O(n) | 衝突が偏る場合 |
| Rehash | O(n) | O(n) | ただし償却 O(1) |
| Rolling Hash 構築 | O(n) | O(n) | prefix/power 前計算 |
| 部分文字列ハッシュ比較 | O(1) | O(1) | 衝突に注意 |

## 6. 実世界での応用例
- キャッシュ、セッション管理、インデックス lookup
- 重複検出、集合演算、join の高速化
- 文字列検索や plagiarism detection の前処理
- 大規模システムでの sharding key 設計の基礎理解

## 7. 演習問題リスト
- ★★: 簡易 HashMap を separate chaining で実装する
- ★★★: 線形探索による open addressing を実装し、削除を tombstone で扱う
- ★★★: 文字列の部分一致判定を Rolling Hash で高速化する
- ★★★★: load factor と probe 回数の関係を実験で可視化する
- ★★★★: 二重 mod の Rolling Hash を実装し衝突耐性を比較する
- ★★★★★: hash flooding 攻撃に対する防御策を設計観点で整理する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, hashing chapter
- Knuth, *The Art of Computer Programming*, Vol. 3, hashing sections
- cp-algorithms on string hashing
- Java HashMap implementation notes and collision mitigation discussions
