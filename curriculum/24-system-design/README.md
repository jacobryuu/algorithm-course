# 24: システム設計とアルゴリズム

## 1. モジュールタイトルと概要
最終モジュールでは、ここまで学んだアルゴリズムを実システムへどう接続するかを扱う。検索エンジン、推薦、分散ストレージ、ストリーム処理を例に、理論上の計算量と実運用のレイテンシ・可用性・近似許容度の折り合いを考える。

## 2. 学習目標
- アルゴリズム選定をシステム要件に結びつけられる
- 検索・推薦・分散システムで典型的なアルゴリズムを説明できる
- 近似アルゴリズムと確率的データ構造の使いどころを判断できる
- レイテンシ・スループット・コスト・精度のトレードオフを整理できる
- 一つの理論手法を複数のシステム設計文脈へ移植できる
- 技術選定レビューで根拠ある議論ができる

## 3. 理論解説
### 1. アルゴリズムは単体で存在しない
本番システムでは、Big-O の良さだけで採用は決まらない。入力分布、アクセスパターン、キャッシュ効率、ネットワーク越しのデータ移動、障害時の再試行まで含めて評価される。アルゴリズムはシステム制約の中で価値を発揮する部品である。

### 2. 検索エンジンと推薦
検索では inverted index、Trie、BM25、候補生成と再ランキングが基本構造となる。推薦では nearest neighbor、graph walk、matrix factorization、bandit、Top-K 集約などが用途に応じて組み合わされる。ここでは「候補集合をいかに速く絞り、その後で高コストモデルを適用するか」が重要な設計原理になる。

### 3. 分散システムでのアルゴリズム
Consistent Hashing、Bloom Filter、sketch、quorum、replication などは、厳密性と運用性のバランスを取るアルゴリズム的工夫である。完全一致や厳密最適ではなく、十分良い近似と再試行可能性を採用することで、システム全体の可用性を高める。

### 4. レビュー観点
シニアエンジニアは「このアルゴリズムは速い」ではなく、「なぜこのワークロードで有効か」「どの障害モードで破綻するか」「データ量が 10 倍になったとき何が支配項になるか」を語る必要がある。本コースの総仕上げとして、個別アルゴリズムをシステム設計言語へ翻訳する力を獲得する。

## 4. 主要アルゴリズム/手法
### 1. Consistent Hashing
ノード追加/削除時の再配置量を抑えつつキー分散を行う。

```text
place servers on hash ring
for each key:
    map key hash to next server clockwise
```

### 2. Heavy Hitters / Top-K
ストリームから頻出項目を近似的または正確に抽出する。候補生成や監視に有用。

```text
for item in stream:
    update counter/sketch
query top candidates periodically
```

### 3. Two-Stage Retrieval
軽量インデックスで候補を絞り、高価なランキングモデルで再評価する。

```text
candidates = fastRetrieve(query)
scored = rerank(candidates, richFeatures)
return topK(scored)
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Consistent Hashing 再配置 | 平均的に小さい | O(number of virtual nodes) | 全再配置を避ける |
| 候補生成 | サブ線形〜対数 | インデックス依存 | 検索要件次第 |
| 再ランキング | O(k log k) 〜 model cost | O(k) | 候補数 k に依存 |
| Bloom / sketch query | O(k) | 小メモリ | 近似許容 |

## 6. 実世界での応用例
- 検索エンジンの inverted index / autocomplete / reranking
- 推薦システムの candidate generation と Top-K 集約
- 分散キャッシュ・KVS の shard 配置
- 監視基盤での heavy hitters・近似集計

## 7. 演習問題リスト
- ★★★: 検索システムの候補生成〜再ランキングの流れを設計する
- ★★★: Consistent Hashing の基本実装を作る
- ★★★★: Bloom Filter をキャッシュ前段に置く設計の利点と欠点を整理する
- ★★★★: 推薦システムで Top-K を返すためのデータ構造を比較する
- ★★★★★: 10 倍スケール時のボトルネックをアルゴリズム観点でレビューする
- ★★★★★: 本コースで学んだ 3 手法以上を組み合わせた実システム設計案を書く

## 8. 参考文献・推薦リソース
- Designing Data-Intensive Applications, Martin Kleppmann
- Mining of Massive Datasets, Leskovec et al.
- Information Retrieval and Recommender Systems textbooks
- Production engineering blogs on search, recommendation, and distributed caching
