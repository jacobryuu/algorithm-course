package algo.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KnapsackDPTest {

  private final KnapsackDP dp = new KnapsackDP();

  @Test
  void solvesZeroOneAndUnboundedVariants() {
    assertEquals(220, dp.knapsack01(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    assertEquals(300, dp.unboundedKnapsack(new int[] {5, 10, 15}, new int[] {10, 30, 20}, 100));
  }

  @Test
  void solvesCoinChangeProblems() {
    assertEquals(3, dp.coinChange(new int[] {1, 2, 5}, 11));
    assertEquals(4, dp.numWaysCoins(new int[] {1, 2, 5}, 5));
  }
}
