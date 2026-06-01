package algo.strings;

import java.util.Arrays;

public class SuffixArray {
  public int[] buildSuffixArray(String s) {
    int n = s.length();
    if (n == 0) {
      return new int[0];
    }
    int[] sa = new int[n];
    int[] rank = new int[n];
    int[] temp = new int[n];
    for (int i = 0; i < n; i++) {
      sa[i] = i;
      rank[i] = s.charAt(i);
    }
    for (int step = 1; step < n; step <<= 1) {
      final int offset = step;
      Integer[] order = new Integer[n];
      for (int i = 0; i < n; i++) {
        order[i] = sa[i];
      }
      Arrays.sort(
          order,
          (a, b) -> {
            if (rank[a] != rank[b]) {
              return Integer.compare(rank[a], rank[b]);
            }
            int ra = a + offset < n ? rank[a + offset] : -1;
            int rb = b + offset < n ? rank[b + offset] : -1;
            return Integer.compare(ra, rb);
          });
      for (int i = 0; i < n; i++) {
        sa[i] = order[i];
      }
      temp[sa[0]] = 0;
      for (int i = 1; i < n; i++) {
        int prev = sa[i - 1];
        int current = sa[i];
        boolean different =
            rank[prev] != rank[current]
                || (prev + offset < n ? rank[prev + offset] : -1)
                    != (current + offset < n ? rank[current + offset] : -1);
        temp[current] = temp[prev] + (different ? 1 : 0);
      }
      System.arraycopy(temp, 0, rank, 0, n);
      if (rank[sa[n - 1]] == n - 1) {
        break;
      }
    }
    return sa;
  }

  public int[] buildLCP(String s, int[] sa) {
    int n = s.length();
    int[] rank = new int[n];
    for (int i = 0; i < n; i++) {
      rank[sa[i]] = i;
    }
    int[] lcp = new int[Math.max(0, n - 1)];
    int height = 0;
    for (int i = 0; i < n; i++) {
      int position = rank[i];
      if (position == 0) {
        continue;
      }
      int j = sa[position - 1];
      while (i + height < n && j + height < n && s.charAt(i + height) == s.charAt(j + height)) {
        height++;
      }
      lcp[position - 1] = height;
      if (height > 0) {
        height--;
      }
    }
    return lcp;
  }

  public int longestRepeatedSubstring(String s) {
    if (s.isEmpty()) {
      return 0;
    }
    int[] sa = buildSuffixArray(s);
    int[] lcp = buildLCP(s, sa);
    int best = 0;
    for (int value : lcp) {
      best = Math.max(best, value);
    }
    return best;
  }

  public int longestCommonSubstring(String s, String t) {
    char separator = 1;
    while (s.indexOf(separator) >= 0 || t.indexOf(separator) >= 0) {
      separator++;
    }
    String combined = s + separator + t;
    int[] sa = buildSuffixArray(combined);
    int[] lcp = buildLCP(combined, sa);
    int boundary = s.length();
    int best = 0;
    for (int i = 1; i < sa.length; i++) {
      boolean leftFromS = sa[i - 1] < boundary;
      boolean rightFromS = sa[i] < boundary;
      if (leftFromS != rightFromS) {
        best = Math.max(best, lcp[i - 1]);
      }
    }
    return best;
  }
}
