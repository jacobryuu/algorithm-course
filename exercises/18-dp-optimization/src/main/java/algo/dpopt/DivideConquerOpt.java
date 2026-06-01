package algo.dpopt;

/** Optimization-flavored DP exercises. */
public class DivideConquerOpt {

  /**
   * Partitions an array into {@code k} contiguous subarrays while minimizing the maximum subarray
   * sum.
   *
   * <p>The implementation uses binary search on the answer. Although the class name references DP
   * optimization, this formulation is the most practical exact solution for the exercise.
   *
   * @param arr non-negative array values
   * @param k number of partitions
   * @return minimal possible value of the largest partition sum
   */
  public long minCostPartition(int[] arr, int k) {
    long low = 0;
    long high = 0;
    for (int value : arr) {
      low = Math.max(low, value);
      high += value;
    }
    while (low < high) {
      long mid = low + (high - low) / 2;
      if (canPartition(arr, k, mid)) {
        high = mid;
      } else {
        low = mid + 1;
      }
    }
    return low;
  }

  private boolean canPartition(int[] arr, int k, long limit) {
    int parts = 1;
    long current = 0;
    for (int value : arr) {
      if (current + value > limit) {
        parts++;
        current = value;
      } else {
        current += value;
      }
    }
    return parts <= k;
  }

  /**
   * Computes the expected search cost of an optimal binary search tree.
   *
   * <p>Arrays {@code p} and {@code q} follow the CLRS convention: {@code p[1..n]} stores successful
   * search frequencies for keys and {@code q[0..n]} stores unsuccessful search frequencies. For
   * this exercise, the arrays are passed zero-indexed as Java arrays of lengths {@code n} and
   * {@code n+1}. The return value is rounded to the nearest integer.
   *
   * @param p successful search frequencies/probabilities for keys
   * @param q unsuccessful search frequencies/probabilities between keys
   * @param n number of keys
   * @return rounded optimal BST cost
   */
  public int optimalBST(double[] p, double[] q, int n) {
    double[][] e = new double[n + 2][n + 1];
    double[][] w = new double[n + 2][n + 1];
    for (int i = 1; i <= n + 1; i++) {
      e[i][i - 1] = q[i - 1];
      w[i][i - 1] = q[i - 1];
    }
    for (int len = 1; len <= n; len++) {
      for (int i = 1; i + len - 1 <= n; i++) {
        int j = i + len - 1;
        e[i][j] = Double.POSITIVE_INFINITY;
        w[i][j] = w[i][j - 1] + p[j - 1] + q[j];
        for (int r = i; r <= j; r++) {
          double candidate = e[i][r - 1] + e[r + 1][j] + w[i][j];
          if (candidate < e[i][j]) {
            e[i][j] = candidate;
          }
        }
      }
    }
    return (int) Math.round(e[1][n]);
  }
}
