package algo.intervaldp;

/** Interval-based dynamic programming exercises. */
public class IntervalDP {

  /**
   * Solves the classic matrix-chain multiplication problem.
   *
   * <p>If matrix {@code i} has dimensions {@code dims[i-1] x dims[i]}, then {@code dims} contains
   * {@code numberOfMatrices + 1} entries.
   *
   * @param dims matrix dimension chain
   * @return minimum scalar multiplication cost
   */
  public int minCostMatrixChainMultiply(int[] dims) {
    int n = dims.length - 1;
    int[][] dp = new int[n][n];
    for (int len = 2; len <= n; len++) {
      for (int left = 0; left + len - 1 < n; left++) {
        int right = left + len - 1;
        dp[left][right] = Integer.MAX_VALUE;
        for (int mid = left; mid < right; mid++) {
          int cost =
              dp[left][mid] + dp[mid + 1][right] + dims[left] * dims[mid + 1] * dims[right + 1];
          dp[left][right] = Math.min(dp[left][right], cost);
        }
      }
    }
    return n == 0 ? 0 : dp[0][n - 1];
  }

  /**
   * Maximizes the coins collected by bursting balloons in the best order.
   *
   * @param nums balloon values
   * @return maximum obtainable coins
   */
  public int burstBalloons(int[] nums) {
    int n = nums.length;
    int[] values = new int[n + 2];
    values[0] = values[n + 1] = 1;
    System.arraycopy(nums, 0, values, 1, n);
    int[][] dp = new int[n + 2][n + 2];
    for (int len = 2; len < n + 2; len++) {
      for (int left = 0; left + len < n + 2; left++) {
        int right = left + len;
        for (int mid = left + 1; mid < right; mid++) {
          dp[left][right] =
              Math.max(
                  dp[left][right],
                  dp[left][mid] + dp[mid][right] + values[left] * values[mid] * values[right]);
        }
      }
    }
    return dp[0][n + 1];
  }

  /**
   * Solves a Stone Game VII style interval game.
   *
   * <p>Players alternately remove the leftmost or rightmost stone. Removing a stone scores the sum
   * of the remaining stones. Both players play optimally. The returned value is the maximum score
   * difference current player minus opponent.
   *
   * @param stoneValues stone values on the table
   * @return optimal score difference
   */
  public int strangeGame(int[] stoneValues) {
    int n = stoneValues.length;
    int[] prefix = new int[n + 1];
    for (int i = 0; i < n; i++) {
      prefix[i + 1] = prefix[i] + stoneValues[i];
    }
    int[][] dp = new int[n][n];
    for (int len = 2; len <= n; len++) {
      for (int left = 0; left + len - 1 < n; left++) {
        int right = left + len - 1;
        int removeLeft = rangeSum(prefix, left + 1, right) - dp[left + 1][right];
        int removeRight = rangeSum(prefix, left, right - 1) - dp[left][right - 1];
        dp[left][right] = Math.max(removeLeft, removeRight);
      }
    }
    return n == 0 ? 0 : dp[0][n - 1];
  }

  private int rangeSum(int[] prefix, int left, int right) {
    if (left > right) {
      return 0;
    }
    return prefix[right + 1] - prefix[left];
  }

  /**
   * Computes the minimum cost to repeatedly merge exactly {@code k} consecutive piles.
   *
   * <p>If it is impossible to end with one pile, the method returns {@code -1}.
   *
   * @param stones pile sizes
   * @param k exact number of consecutive piles that may be merged at each step
   * @return minimum total cost or {@code -1}
   */
  public int minCostMergingStones(int[] stones, int k) {
    int n = stones.length;
    if ((n - 1) % (k - 1) != 0) {
      return -1;
    }
    int[] prefix = new int[n + 1];
    for (int i = 0; i < n; i++) {
      prefix[i + 1] = prefix[i] + stones[i];
    }
    int[][] dp = new int[n][n];
    for (int len = k; len <= n; len++) {
      for (int left = 0; left + len - 1 < n; left++) {
        int right = left + len - 1;
        dp[left][right] = Integer.MAX_VALUE / 4;
        for (int mid = left; mid < right; mid += k - 1) {
          dp[left][right] = Math.min(dp[left][right], dp[left][mid] + dp[mid + 1][right]);
        }
        if ((len - 1) % (k - 1) == 0) {
          dp[left][right] += prefix[right + 1] - prefix[left];
        }
      }
    }
    return n == 0 ? 0 : dp[0][n - 1];
  }
}
