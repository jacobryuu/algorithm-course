package algo.dp;

import java.util.Arrays;

/** Knapsack-style dynamic programming exercises. */
public class KnapsackDP {

  /**
   * Solves the 0/1 knapsack problem in {@code O(n * capacity)} time.
   *
   * @param weights item weights
   * @param values item values
   * @param capacity maximum allowed total weight
   * @return maximum obtainable value
   */
  public int knapsack01(int[] weights, int[] values, int capacity) {
    int[] dp = new int[capacity + 1];
    for (int i = 0; i < weights.length; i++) {
      for (int c = capacity; c >= weights[i]; c--) {
        dp[c] = Math.max(dp[c], dp[c - weights[i]] + values[i]);
      }
    }
    return dp[capacity];
  }

  /**
   * Solves the unbounded knapsack problem where each item may be taken multiple times.
   *
   * @param weights item weights
   * @param values item values
   * @param capacity maximum allowed total weight
   * @return maximum obtainable value
   */
  public int unboundedKnapsack(int[] weights, int[] values, int capacity) {
    int[] dp = new int[capacity + 1];
    for (int i = 0; i < weights.length; i++) {
      for (int c = weights[i]; c <= capacity; c++) {
        dp[c] = Math.max(dp[c], dp[c - weights[i]] + values[i]);
      }
    }
    return dp[capacity];
  }

  /**
   * Computes the minimum number of coins needed to make an amount.
   *
   * @param coins available coin denominations
   * @param amount target amount
   * @return minimum coin count, or {@code -1} if impossible
   */
  public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1);
    dp[0] = 0;
    for (int coin : coins) {
      for (int value = coin; value <= amount; value++) {
        dp[value] = Math.min(dp[value], dp[value - coin] + 1);
      }
    }
    return dp[amount] > amount ? -1 : dp[amount];
  }

  /**
   * Counts the number of combinations of coins that sum to an amount.
   *
   * <p>Order does not matter: combinations differing only by permutation are counted once.
   *
   * @param coins available coin denominations
   * @param amount target amount
   * @return number of combinations
   */
  public int numWaysCoins(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    dp[0] = 1;
    for (int coin : coins) {
      for (int value = coin; value <= amount; value++) {
        dp[value] += dp[value - coin];
      }
    }
    return dp[amount];
  }
}
