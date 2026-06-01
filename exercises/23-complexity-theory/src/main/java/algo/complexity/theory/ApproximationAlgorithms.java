package algo.complexity.theory;

import java.util.Arrays;

public class ApproximationAlgorithms {
  public int[] vertexCoverApprox(int n, int[][] edges) {
    boolean[] chosen = new boolean[n];
    for (int[] edge : edges) {
      if (!chosen[edge[0]] && !chosen[edge[1]]) {
        chosen[edge[0]] = true;
        chosen[edge[1]] = true;
      }
    }
    return java.util.stream.IntStream.range(0, n).filter(i -> chosen[i]).toArray();
  }

  public double knapsackFPTAS(int[] weights, int[] values, int capacity, double epsilon) {
    int n = values.length;
    int maxValue = Arrays.stream(values).max().orElse(0);
    if (n == 0 || maxValue == 0) {
      return 0;
    }
    double scale = epsilon * maxValue / n;
    if (scale <= 0) {
      scale = 1.0;
    }
    int[] scaled = new int[n];
    int scaledSum = 0;
    for (int i = 0; i < n; i++) {
      scaled[i] = Math.max(1, (int) Math.floor(values[i] / scale));
      scaledSum += scaled[i];
    }
    int inf = Integer.MAX_VALUE / 4;
    int[] dp = new int[scaledSum + 1];
    int[] actual = new int[scaledSum + 1];
    Arrays.fill(dp, inf);
    dp[0] = 0;
    for (int i = 0; i < n; i++) {
      for (int v = scaledSum; v >= scaled[i]; v--) {
        if (dp[v - scaled[i]] != inf && dp[v - scaled[i]] + weights[i] < dp[v]) {
          dp[v] = dp[v - scaled[i]] + weights[i];
          actual[v] = actual[v - scaled[i]] + values[i];
        }
      }
    }
    int best = 0;
    for (int v = 0; v <= scaledSum; v++) {
      if (dp[v] <= capacity) {
        best = Math.max(best, actual[v]);
      }
    }
    return best;
  }
}
