# アルゴリズムコース（シニアエンジニア向け）

## コース概要
本コースは、**シニアエンジニア**を対象に、アルゴリズムとデータ構造を **Java 17** で体系的に再学習するための実践的カリキュラムである。単なる面接対策ではなく、レビュー、性能議論、設計判断、システム最適化に直結するレベルで理解することを目的とする。各モジュールは理論・証明・疑似コード・演習・Java 実装演習の 5 層で構成され、後半では検索、推薦、分散システムなど実世界の設計へ接続する。

## 学習の進め方
1. **curriculum/** の README を読み、理論・証明・代表手法を整理する。
2. 各モジュールに対応する **exercises/** で Java 実装とテストを書き、理解を定着させる。
3. 各トピックで「状態/不変条件/正しさ/計算量/境界条件」を必ず言語化する。
4. 実装後は、なぜそのアルゴリズムを選んだかをコードレビュー形式で説明する。
5. 6 フェーズを通じて、基礎 → データ構造 → グラフ → DP → 高度構造 → 実システム応用の順に進む。

## 24モジュール一覧（フェーズ別）

| フェーズ | モジュール | トピック |
|---|---|---|
| Phase 1（基礎固め） | 01: 計算量解析 | Big-O/Ω/Θ、Master定理、漸化式、償却解析 |
| Phase 1（基礎固め） | 02: 配列・文字列 | Two Pointers、Sliding Window、Prefix Sum |
| Phase 1（基礎固め） | 03: 連結リスト | Floyd's Cycle Detection、Reverse、Merge |
| Phase 1（基礎固め） | 04: スタック・キュー | Monotonic Stack/Queue、Deque応用 |
| Phase 1（基礎固め） | 05: 再帰・分割統治 | Merge Sort、Quick Sort、Binary Search応用 |
| Phase 2（コアデータ構造） | 06: ハッシュテーブル | 設計・衝突解決・Rolling Hash |
| Phase 2（コアデータ構造） | 07: ヒープ・優先度付きキュー | Top-K、外部ソート、スケジューリング |
| Phase 2（コアデータ構造） | 08: 二分探索木・BST | AVL/Red-Black Tree概論、TreeMap活用 |
| Phase 2（コアデータ構造） | 09: Trie（トライ木） | 文字列検索・オートコンプリート |
| Phase 2（コアデータ構造） | 10: Union-Find（Disjoint Set） | 経路圧縮・Union by Rank、クラスタリング応用 |
| Phase 3（グラフアルゴリズム） | 11: BFS/DFS | トポロジカルソート、連結成分、二部グラフ判定 |
| Phase 3（グラフアルゴリズム） | 12: 最短経路 | Dijkstra、Bellman-Ford、Floyd-Warshall |
| Phase 3（グラフアルゴリズム） | 13: 最小全域木 | Kruskal、Prim、証明 |
| Phase 3（グラフアルゴリズム） | 14: ネットワークフロー | Max-Flow/Min-Cut（Ford-Fulkerson、Edmonds-Karp） |
| Phase 4（動的計画法） | 15: DP基礎 | Memoization vs Tabulation、状態設計 |
| Phase 4（動的計画法） | 16: 区間DP・木DP | Matrix Chain、Interval Scheduling |
| Phase 4（動的計画法） | 17: ビットDP・桁DP | TSP、組み合わせ最適化 |
| Phase 4（動的計画法） | 18: DP最適化 | Divide and Conquer Opt、Convex Hull Trick |
| Phase 5（高度なデータ構造） | 19: Segment Tree / BIT | Range Query、Lazy Propagation |
| Phase 5（高度なデータ構造） | 20: 文字列アルゴリズム | KMP、Z-Algorithm、Rabin-Karp、Suffix Array |
| Phase 6（実践・理論） | 21: 貪欲アルゴリズム | 証明手法（Exchange Argument）、スケジューリング |
| Phase 6（実践・理論） | 22: 乱択アルゴリズム | Randomized QuickSort、Skip List、Bloom Filter |
| Phase 6（実践・理論） | 23: 計算複雑性理論 | P/NP/NP完全、還元、近似アルゴリズム |
| Phase 6（実践・理論） | 24: システム設計とアルゴリズム | 実世界応用（検索エンジン、レコメンド、分散システム） |

## 前提知識
- Java の基本構文、Generics、Collections Framework、例外処理に習熟していること
- 基本的な離散数学（集合、写像、帰納法、グラフの基礎）を理解していること
- 時間計算量・空間計算量の初歩を知っていること
- IDE / Maven / JUnit を用いた日常的な開発経験があること
- コードレビュー、設計議論、パフォーマンスチューニングの実務経験があるとなお良い

## 学習目標
- アルゴリズムの正しさを **不変条件・帰納法・交換引数・カット性** などで説明できる
- データ構造とアルゴリズムを **ワークロード・レイテンシ・メモリ・保守性** の観点で選択できる
- Java でテスト可能かつレビューしやすい実装を書ける
- グラフ、DP、文字列、高度データ構造を横断して再利用可能な設計パターンを獲得する
- 実システム設計において、理論上の複雑性と現実のトレードオフを橋渡しできる

## リポジトリ構成
- `curriculum/`: 各モジュールの理論カリキュラム
- `exercises/`: Maven マルチモジュールによる Java 演習プロジェクト
- `pom.xml`: ルート親 POM

各モジュールは、まず理論を読み、次に実装し、最後に「なぜその設計が妥当か」を説明できる状態まで到達することを推奨する。
