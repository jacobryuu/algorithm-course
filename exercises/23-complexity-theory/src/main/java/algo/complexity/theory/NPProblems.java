package algo.complexity.theory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NPProblems {
  public boolean subsetSumExists(int[] nums, int target) {
    if (target < 0) {
      return false;
    }
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    for (int num : nums) {
      for (int sum = target; sum >= num; sum--) {
        dp[sum] |= dp[sum - num];
      }
    }
    return dp[target];
  }

  public int[] greedySetCover(int[][] sets, int universeSize) {
    boolean[] covered = new boolean[universeSize];
    int coveredCount = 0;
    List<Integer> selected = new ArrayList<>();
    while (coveredCount < universeSize) {
      int bestSet = -1;
      int bestGain = 0;
      for (int i = 0; i < sets.length; i++) {
        int gain = 0;
        for (int element : sets[i]) {
          if (!covered[element]) {
            gain++;
          }
        }
        if (gain > bestGain) {
          bestGain = gain;
          bestSet = i;
        }
      }
      if (bestSet == -1) {
        break;
      }
      selected.add(bestSet);
      for (int element : sets[bestSet]) {
        if (!covered[element]) {
          covered[element] = true;
          coveredCount++;
        }
      }
    }
    return selected.stream().mapToInt(Integer::intValue).toArray();
  }

  public int[] tspDPExact(int[][] dist) {
    int n = dist.length;
    if (n == 0) {
      return new int[0];
    }
    int fullMask = 1 << n;
    int[][] dp = new int[fullMask][n];
    int[][] parent = new int[fullMask][n];
    for (int[] row : dp) {
      Arrays.fill(row, Integer.MAX_VALUE / 4);
    }
    for (int[] row : parent) {
      Arrays.fill(row, -1);
    }
    dp[1][0] = 0;
    for (int mask = 1; mask < fullMask; mask++) {
      for (int last = 0; last < n; last++) {
        if ((mask & (1 << last)) == 0 || dp[mask][last] >= Integer.MAX_VALUE / 8) {
          continue;
        }
        for (int next = 0; next < n; next++) {
          if ((mask & (1 << next)) != 0) {
            continue;
          }
          int nextMask = mask | (1 << next);
          int candidate = dp[mask][last] + dist[last][next];
          if (candidate < dp[nextMask][next]) {
            dp[nextMask][next] = candidate;
            parent[nextMask][next] = last;
          }
        }
      }
    }
    int bestEnd = 0;
    int bestCost = Integer.MAX_VALUE;
    int finalMask = fullMask - 1;
    for (int last = 1; last < n; last++) {
      int candidate = dp[finalMask][last] + dist[last][0];
      if (candidate < bestCost) {
        bestCost = candidate;
        bestEnd = last;
      }
    }
    int[] route = new int[n + 1];
    route[n] = 0;
    int mask = finalMask;
    int current = bestEnd;
    for (int i = n - 1; i >= 1; i--) {
      route[i] = current;
      int previous = parent[mask][current];
      mask ^= 1 << current;
      current = previous;
    }
    route[0] = 0;
    return route;
  }

  public int[] tspGreedyApprox(int[][] dist) {
    int n = dist.length;
    boolean[] visited = new boolean[n];
    int[] route = new int[n + 1];
    route[0] = 0;
    visited[0] = true;
    for (int i = 1; i < n; i++) {
      int previous = route[i - 1];
      int best = -1;
      for (int candidate = 0; candidate < n; candidate++) {
        if (!visited[candidate]
            && (best == -1 || dist[previous][candidate] < dist[previous][best])) {
          best = candidate;
        }
      }
      route[i] = best;
      visited[best] = true;
    }
    route[n] = 0;
    return route;
  }
}
