# 20: 文字列アルゴリズム

## 1. モジュールタイトルと概要
文字列アルゴリズムはログ検索、全文検索、バイオ情報、検知系システムなどで重要である。本モジュールでは prefix function、Z-Algorithm、Rabin-Karp、Suffix Array を軸に、文字列の自己相似構造と高速一致判定を学ぶ。

## 2. 学習目標
- 文字列探索を前処理 + 照合として設計できる
- KMP の failure function を理解できる
- Z-Algorithm の区間再利用を説明できる
- Rabin-Karp の確率的性質を理解できる
- Suffix Array の構築原理と検索応用を理解できる
- 問題特性に応じて手法を選択できる

## 3. 理論解説
### 1. 文字列探索の発想
単純照合は最悪 O(nm) になりうる。高速化の鍵は、すでに比較した情報を再利用することにある。KMP は prefix/suffix の自己一致、Z-Algorithm は先頭との一致区間、Rabin-Karp はハッシュ、Suffix Array は全 suffix の順序を使う。どの情報を前計算するかで手法が分かれる。

### 2. KMP と Z-Algorithm
KMP の prefix function `pi[i]` は、`s[0..i]` の proper prefix かつ suffix である最長長を表す。ミスマッチ時にどこまで戻ればよいかを教える。一方 Z-Algorithm は各位置 i から始まる prefix との最長一致長を持ち、パターン照合や文字列性質判定で強力である。どちらも線形時間で「比較のやり直し」を消している。

### 3. Suffix Array
全 suffix を辞書順に並べることで、部分文字列検索・最長共通接頭辞・繰り返し検出が高速化される。構築は doubling 法などで `O(n log n)` が代表的。Suffix Tree より実装容易で、現場ではメモリ面でも扱いやすい。大量テキスト処理ではインデックス構築コストとクエリ頻度のバランスを見る必要がある。

## 4. 主要アルゴリズム/手法
### 1. KMP prefix function
失敗時にどこまで一致情報を再利用できるかを配列化する。

```text
function prefixFunction(s):
    pi = [0] * len(s)
    for i in range(1, len(s)):
        j = pi[i-1]
        while j > 0 and s[i] != s[j]:
            j = pi[j-1]
        if s[i] == s[j]: j += 1
        pi[i] = j
    return pi
```

### 2. Z-Algorithm
現在の Z-box を再利用し、各位置の prefix 一致長を求める。

```text
function zAlgorithm(s):
    z = [0] * len(s)
    l = r = 0
    for i in range(1, len(s)):
        if i < r: z[i] = min(r - i, z[i - l])
        while i + z[i] < len(s) and s[z[i]] == s[i + z[i]]:
            z[i] += 1
        if i + z[i] > r:
            l = i
            r = i + z[i]
    return z
```

### 3. Suffix Array（doubling 法）
長さ 2^k の prefix のランクから 2^{k+1} のランクを構築する。

```text
k = 1
rank = initial char ranks
while k < n:
    sort suffixes by (rank[i], rank[i+k])
    rebuild ranks
    k *= 2
```

## 5. 計算量まとめ
| 手法 | 時間計算量 | 空間計算量 | 備考 |
|---|---:|---:|---|
| KMP | O(n+m) | O(m) | 1 パターン探索 |
| Z-Algorithm | O(n) | O(n) | prefix 一致情報 |
| Rabin-Karp | 期待 O(n+m) | O(1)〜O(n) | 衝突前提あり |
| Suffix Array 構築 | O(n log n) | O(n) | doubling 法 |
| Suffix Array 検索 | O(m log n) | O(1) | 二分探索 |

## 6. 実世界での応用例
- 全文検索、ログ探索、パターン検知
- DNA/タンパク質配列解析
- 不正入力検知、禁止語フィルタリング
- 重複文書検出やコンテンツ比較

## 7. 演習問題リスト
- ★★★: KMP で部分文字列探索を実装する
- ★★★: Z-Algorithm を使って prefix 一致を求める
- ★★★★: Rabin-Karp と KMP の特性差を比較する
- ★★★★: Suffix Array を構築しパターン検索を行う
- ★★★★★: LCP 配列を追加して最長反復部分文字列を求める
- ★★★★★: 文字列検索基盤をどのアルゴリズムで作るべきか要件から判断する

## 8. 参考文献・推薦リソース
- Dan Gusfield, *Algorithms on Strings, Trees, and Sequences*
- cp-algorithms on prefix function, Z-function, suffix array
- CLRS string matching chapter
- Information retrieval texts and production search system notes
