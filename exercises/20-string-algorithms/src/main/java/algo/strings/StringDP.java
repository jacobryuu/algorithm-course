package algo.strings;

public class StringDP {
  public boolean isInterleaving(String s1, String s2, String s3) {
    if (s1.length() + s2.length() != s3.length()) {
      return false;
    }
    boolean[] dp = new boolean[s2.length() + 1];
    dp[0] = true;
    for (int j = 1; j <= s2.length(); j++) {
      dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
    }
    for (int i = 1; i <= s1.length(); i++) {
      dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
      for (int j = 1; j <= s2.length(); j++) {
        char target = s3.charAt(i + j - 1);
        dp[j] = (dp[j] && s1.charAt(i - 1) == target) || (dp[j - 1] && s2.charAt(j - 1) == target);
      }
    }
    return dp[s2.length()];
  }

  public int longestPalindromicSubsequence(String s) {
    int n = s.length();
    int[][] dp = new int[n][n];
    for (int i = n - 1; i >= 0; i--) {
      dp[i][i] = 1;
      for (int j = i + 1; j < n; j++) {
        if (s.charAt(i) == s.charAt(j)) {
          dp[i][j] = dp[i + 1][j - 1] + 2;
        } else {
          dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
        }
      }
    }
    return n == 0 ? 0 : dp[0][n - 1];
  }

  public int minCutPalindrome(String s) {
    int n = s.length();
    boolean[][] palindrome = new boolean[n][n];
    int[] cuts = new int[n];
    for (int end = 0; end < n; end++) {
      cuts[end] = end;
      for (int start = 0; start <= end; start++) {
        if (s.charAt(start) == s.charAt(end)
            && (end - start <= 2 || palindrome[start + 1][end - 1])) {
          palindrome[start][end] = true;
          cuts[end] = start == 0 ? 0 : Math.min(cuts[end], cuts[start - 1] + 1);
        }
      }
    }
    return n == 0 ? 0 : cuts[n - 1];
  }

  public String longestPalindromicSubstring(String s) {
    if (s.isEmpty()) {
      return "";
    }
    char[] transformed = new char[s.length() * 2 + 3];
    transformed[0] = '^';
    transformed[transformed.length - 1] = '$';
    for (int i = 0; i < s.length(); i++) {
      transformed[2 * i + 1] = '#';
      transformed[2 * i + 2] = s.charAt(i);
    }
    transformed[transformed.length - 2] = '#';
    int[] radius = new int[transformed.length];
    int center = 0;
    int right = 0;
    int bestCenter = 0;
    int bestRadius = 0;
    for (int i = 1; i < transformed.length - 1; i++) {
      int mirror = 2 * center - i;
      if (i < right) {
        radius[i] = Math.min(right - i, radius[mirror]);
      }
      while (transformed[i + radius[i] + 1] == transformed[i - radius[i] - 1]) {
        radius[i]++;
      }
      if (i + radius[i] > right) {
        center = i;
        right = i + radius[i];
      }
      if (radius[i] > bestRadius) {
        bestRadius = radius[i];
        bestCenter = i;
      }
    }
    int start = (bestCenter - bestRadius) / 2;
    return s.substring(start, start + bestRadius);
  }
}
