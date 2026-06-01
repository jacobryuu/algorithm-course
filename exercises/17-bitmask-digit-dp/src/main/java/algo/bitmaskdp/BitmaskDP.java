package algo.bitmaskdp;

import java.util.Arrays;

/** Bitmask dynamic-programming exercises on subsets. */
public class BitmaskDP {

  /**
   * Computes the weight of the shortest Hamiltonian path in a complete weighted graph.
   *
   * <p>The path may start and end at any vertices, but it must visit every vertex exactly once. The
   * implementation runs in {@code O(2^n * n^2)} time.
   *
   * @param dist complete distance matrix
   * @return minimum Hamiltonian path cost
   */
  public int shortestHamiltonianPath(int[][] dist) {
    int n = dist.length;
    int fullMask = 1 << n;
    int[][] dp = new int[fullMask][n];
    int inf = Integer.MAX_VALUE / 4;
    for (int mask = 0; mask < fullMask; mask++) {
      Arrays.fill(dp[mask], inf);
    }
    for (int i = 0; i < n; i++) {
      dp[1 << i][i] = 0;
    }
    for (int mask = 1; mask < fullMask; mask++) {
      for (int last = 0; last < n; last++) {
        if ((mask & (1 << last)) == 0 || dp[mask][last] == inf) {
          continue;
        }
        for (int next = 0; next < n; next++) {
          if ((mask & (1 << next)) == 0) {
            int nextMask = mask | (1 << next);
            dp[nextMask][next] = Math.min(dp[nextMask][next], dp[mask][last] + dist[last][next]);
          }
        }
      }
    }
    int answer = inf;
    for (int last = 0; last < n; last++) {
      answer = Math.min(answer, dp[fullMask - 1][last]);
    }
    return answer;
  }

  /**
   * Assigns each worker to exactly one task with minimum total absolute mismatch cost.
   *
   * <p>The cost of assigning worker {@code i} to task {@code j} is {@code |workers[i] - tasks[j]|}.
   * The arrays must have equal length.
   *
   * @param workers worker skill levels
   * @param tasks task difficulty levels
   * @return minimum total assignment cost
   */
  public int minimumCostToAssignTasks(int[] workers, int[] tasks) {
    if (workers.length != tasks.length) {
      throw new IllegalArgumentException("workers and tasks must have the same length");
    }
    int n = workers.length;
    int fullMask = 1 << n;
    int[] dp = new int[fullMask];
    Arrays.fill(dp, Integer.MAX_VALUE / 4);
    dp[0] = 0;
    for (int mask = 0; mask < fullMask; mask++) {
      int worker = Integer.bitCount(mask);
      if (worker >= n) {
        continue;
      }
      for (int task = 0; task < n; task++) {
        if ((mask & (1 << task)) == 0) {
          int nextMask = mask | (1 << task);
          dp[nextMask] = Math.min(dp[nextMask], dp[mask] + Math.abs(workers[worker] - tasks[task]));
        }
      }
    }
    return dp[fullMask - 1];
  }

  /**
   * Counts unique partitions of the set into two subsets with equal sum.
   *
   * <p>Subset/complement pairs are considered the same partition, so the subset-count DP is divided
   * by two at the end.
   *
   * @param nums input multiset of non-negative integers
   * @return number of equal-sum bipartitions
   */
  public int countWaysPartition(int[] nums) {
    int sum = 0;
    for (int num : nums) {
      sum += num;
    }
    if ((sum & 1) == 1) {
      return 0;
    }
    int target = sum / 2;
    long[] dp = new long[target + 1];
    dp[0] = 1;
    for (int num : nums) {
      for (int s = target; s >= num; s--) {
        dp[s] += dp[s - num];
      }
    }
    return (int) (dp[target] / 2);
  }
}
