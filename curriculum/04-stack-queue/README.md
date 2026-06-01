# 04: スタック・キュー

## 1. モジュールタイトルと概要
スタックとキューは単純な抽象データ型に見えるが、制約付き履歴管理・局所最適更新・逐次処理の本質を備えている。本モジュールでは LIFO/FIFO という基本から、単調スタック・単調キュー・Deque を用いた最適化パターンを学び、線形時間への落とし込み方とその証明を扱う。

## 2. 学習目標
- LIFO/FIFO が問題構造とどう対応するか説明できる
- 単調スタック/キューが保持する不変条件を記述できる
- Next Greater Element 系問題を線形時間化できる
- Deque を用いた 0-1 BFS や sliding window maximum を実装できる
- 配列実装と連結リスト実装のトレードオフを説明できる
- 償却解析を用いて各要素が高々 1 回 push/pop されることを示せる

## 3. 理論解説
### 1. 制約付き履歴としてのスタック
スタックは「直近の未解決項目」を管理する。括弧列、再帰の模倣、式評価などはすべてこの抽象に還元できる。単調スタックではさらに要素間の大小関係を不変条件に組み込み、将来不要になる候補を事前に捨てる。これにより、二重ループに見える処理が各要素 1 push + 1 pop の償却 O(n) に落ちる。

### 2. キューと単調キュー
キューは到着順序を保存するため、最短手数問題やストリーム処理で自然に現れる。単調キューでは、ウィンドウの外に出た要素を捨てつつ、後続要素に劣る候補も除去する。結果としてキュー先頭が常に最良候補になる。これは DP 最適化やリアルタイムメトリクス集計にも直結する考え方である。

### 3. Deque の表現力
Deque は両端操作を O(1) で行えるため、スライディングウィンドウ最大値、0-1 BFS、回文探索など幅広い用途を持つ。重要なのは「どちらの端が何を表すか」を厳密に決めることだ。曖昧なまま実装すると、古い要素の除去と新しい要素の挿入が衝突しやすい。

## 4. 主要アルゴリズム/手法
### 1. Next Greater Element（単調減少スタック）
スタックには「まだ次に大きい要素が見つかっていない index」を保持する。新しい要素が来たときに解決できる index をまとめて処理する。

```text
function nextGreater(a):
    ans = array(len(a), -1)
    st = emptyStack()
    for i in range(0, len(a)):
        while not st.empty() and a[st.top()] < a[i]:
            ans[st.pop()] = a[i]
        st.push(i)
    return ans
```

### 2. Sliding Window Maximum（単調キュー）
Deque 内の index は値が単調減少になるよう保つ。先頭は常に現在ウィンドウの最大値候補。

```text
function maxWindow(a, k):
    dq = emptyDeque()
    out = []
    for i in range(0, len(a)):
        while not dq.empty() and dq.front() <= i - k:
            dq.popFront()
        while not dq.empty() and a[dq.back()] <= a[i]:
            dq.popBack()
        dq.pushBack(i)
        if i >= k - 1:
            out.append(a[dq.front()])
    return out
```

### 3. 0-1 BFS
辺重みが 0 または 1 のとき、重み 0 の遷移は前方、重み 1 は後方へ push することで Dijkstra を線形に近い形へ簡約できる。

```text
function zeroOneBfs(graph, s):
    dist = [INF] * n
    dist[s] = 0
    dq = deque([s])
    while dq not empty:
        v = dq.popFront()
        for (to, w) in graph[v]:
            if dist[to] > dist[v] + w:
                dist[to] = dist[v] + w
                if w == 0: dq.pushFront(to)
                else: dq.pushBack(to)
    return dist
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| スタック push/pop | O(1) | O(1) | 配列/Deque 実装 |
| キュー enqueue/dequeue | O(1) | O(1) | リングバッファ実装が有効 |
| 単調スタック系 | O(n) | O(n) | 各 index は 1 回 push/pop |
| Sliding Window Maximum | O(n) | O(k) | Deque 利用 |
| 0-1 BFS | O(V+E) | O(V) | 一般 Dijkstra より軽量 |

## 6. 実世界での応用例
- 監視メトリクスの移動最大/最小値計算
- コンパイラやパーサの括弧・式評価
- 最短遷移コストが 0/1 に離散化できる状態遷移問題
- ヒストグラム最大長方形や可視領域計算などの幾何的スキャン

## 7. 演習問題リスト
- ★★: 括弧列が妥当かをスタックで判定する
- ★★★: Next Greater Element を単調スタックで実装する
- ★★★: Sliding Window Maximum を Deque で実装する
- ★★★★: Largest Rectangle in Histogram を単調スタックで解く
- ★★★★: 0-1 BFS と Dijkstra の使い分けを説明し実装する
- ★★★★★: 単調キューを用いた DP 最適化の具体例を一つ実装する

## 8. 参考文献・推薦リソース
- T. H. Cormen et al., *Introduction to Algorithms*, stacks and queues basics
- Competitive Programming 4, monotonic queue and deque optimization sections
- cp-algorithms articles on monotonic stack, monotonic queue, and 0-1 BFS
- Engineering blogs on streaming maxima/minima in observability systems
