# 21: 貪欲アルゴリズム

## 1. モジュールタイトルと概要
貪欲法は局所最適な選択を積み上げて大域最適を得る手法だが、成立条件の見極めが最も難しい。本モジュールでは exchange argument、stays-ahead、cut property、matroid 的視点を通じて、正しい greedy を設計・証明する力を養う。

## 2. 学習目標
- Greedy が成立する問題構造を見抜ける
- exchange argument と stays-ahead を使い分けられる
- interval scheduling など典型問題を証明付きで説明できる
- 貪欲で解けない問題との違いを説明できる
- 局所選択規則が仕様にどう対応するか整理できる
- Greedy + データ構造の組み合わせを設計できる

## 3. 理論解説
### 1. 貪欲法の成立条件
Greedy が有効なのは、局所的に最善な選択をしても、最適解集合の中にその選択を含むものが必ず存在する場合である。これを示す典型が exchange argument で、任意の最適解を greedy 解に「交換」しても悪化しないことを示す。証明なしの直感適用は危険である。

### 2. Interval Scheduling
終了時刻最小の仕事を先に選ぶ規則は、残り時間を最大化する意味で安全である。開始時刻最小や長さ最小では一般に失敗する。このように、局所規則の候補を複数検討し、どれが交換可能性を持つかを見極めるのが greedy 設計の本質である。

### 3. Matroid 的視点
すべてを厳密に matroid まで抽象化する必要はないが、「独立集合が交換性を持つ構造では greedy が強い」という感覚は有用である。MST の cut property も広い意味では greedy の安全性を保証する構造理解に属する。

## 4. 主要アルゴリズム/手法
### 1. Interval Scheduling
終了時刻が最も早い仕事を順に選ぶ古典 greedy。

```text
sort intervals by end
lastEnd = -INF
selected = []
for interval in intervals:
    if interval.start >= lastEnd:
        selected.append(interval)
        lastEnd = interval.end
```

### 2. Huffman Coding
最小頻度 2 ノードを繰り返し併合する greedy。証明は交換可能性と部分構造に基づく。

```text
pq = minHeap(frequencies)
while pq.size() > 1:
    a = pq.pop()
    b = pq.pop()
    pq.push(merge(a, b))
```

### 3. Deadline Scheduling with PQ
締切順に処理し、選んだ仕事の所要時間和が締切を超えたら最も長い仕事を捨てる。

```text
sort jobs by deadline
current = 0
pq = maxHeap()
for job in jobs:
    current += job.duration
    pq.push(job.duration)
    if current > job.deadline:
        current -= pq.pop()
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| Interval Scheduling | O(n log n) | O(1) | ソート支配 |
| Huffman Coding | O(n log n) | O(n) | 優先度付きキュー利用 |
| Deadline Scheduling | O(n log n) | O(n) | PQ 管理 |
| Greedy choice validation | - | - | 証明が本体 |

## 6. 実世界での応用例
- スケジューリング、帯域割当、ジョブ選択
- 圧縮アルゴリズム、符号設計
- キャッシュ方針や resource allocation の近似設計
- ネットワーク設計や最小骨格抽出

## 7. 演習問題リスト
- ★★: interval scheduling を実装する
- ★★★: Huffman Coding を構築し平均符号長を計算する
- ★★★: 締切付きジョブ最大化問題を PQ 付き greedy で解く
- ★★★★: 終了時刻最小規則の exchange argument を書く
- ★★★★: greedy では解けない重み付き interval scheduling との違いを説明する
- ★★★★★: matroid が関係する greedy 問題を一つ調べ、成立理由をまとめる

## 8. 参考文献・推薦リソース
- Kleinberg & Tardos, *Algorithm Design*, greedy algorithms
- CLRS, greedy strategies chapter
- Lecture notes on exchange arguments and matroids
- Production scheduling and compression system design resources
