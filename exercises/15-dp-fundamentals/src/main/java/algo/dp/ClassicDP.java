package algo.dp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Foundational dynamic-programming problems on strings and sequences. */
public class ClassicDP {

  /**
   * Computes the length of the longest common subsequence between two strings.
   *
   * <p>Characters must appear in order but need not be contiguous. For example, {@code LCS("abcde",
   * "ace") = 3}.
   *
   * @param s1 first string
   * @param s2 second string
   * @return LCS length
   */
  public int longestCommonSubsequence(String s1, String s2) {
    int m = s1.length();
    int n = s2.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1] + 1;
        } else {
          dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
        }
      }
    }
    return dp[m][n];
  }

  /**
   * Finds the length of the longest strictly increasing subsequence in {@code O(n log n)} time.
   *
   * <p>The patience-sorting idea maintains the smallest possible tail for each subsequence length.
   *
   * @param nums input sequence
   * @return LIS length
   */
  public int longestIncreasingSubsequence(int[] nums) {
    int[] tails = new int[nums.length];
    int size = 0;
    for (int num : nums) {
      int idx = Arrays.binarySearch(tails, 0, size, num);
      if (idx < 0) {
        idx = -idx - 1;
      }
      tails[idx] = num;
      if (idx == size) {
        size++;
      }
    }
    return size;
  }

  /**
   * Computes Levenshtein edit distance using insert, delete, and replace operations.
   *
   * @param word1 first word
   * @param word2 second word
   * @return minimum edit distance
   */
  public int editDistance(String word1, String word2) {
    int m = word1.length();
    int n = word2.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 0; i <= m; i++) {
      dp[i][0] = i;
    }
    for (int j = 0; j <= n; j++) {
      dp[0][j] = j;
    }
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1];
        } else {
          dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
        }
      }
    }
    return dp[m][n];
  }

  /**
   * Determines whether a string can be segmented into dictionary words.
   *
   * <p>Example: {@code "leetcode"} can be segmented using {@code ["leet", "code"]}.
   *
   * @param s target string
   * @param wordDict available dictionary words
   * @return {@code true} if a full segmentation exists
   */
  public boolean wordBreak(String s, List<String> wordDict) {
    Set<String> dict = new HashSet<>(wordDict);
    boolean[] dp = new boolean[s.length() + 1];
    dp[0] = true;
    for (int i = 1; i <= s.length(); i++) {
      for (int j = 0; j < i; j++) {
        if (dp[j] && dict.contains(s.substring(j, i))) {
          dp[i] = true;
          break;
        }
      }
    }
    return dp[s.length()];
  }
}
