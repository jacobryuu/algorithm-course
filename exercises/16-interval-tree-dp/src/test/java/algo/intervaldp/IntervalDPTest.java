package algo.intervaldp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class IntervalDPTest {

  private final IntervalDP dp = new IntervalDP();

  @Test
  void solvesClassicIntervalProblems() {
    assertEquals(26000, dp.minCostMatrixChainMultiply(new int[] {40, 20, 30, 10, 30}));
    assertEquals(167, dp.burstBalloons(new int[] {3, 1, 5, 8}));
    assertEquals(6, dp.strangeGame(new int[] {5, 3, 1, 4, 2}));
  }

  @Test
  void mergingStonesRejectsImpossibleConfigurations() {
    assertEquals(20, dp.minCostMergingStones(new int[] {3, 2, 4, 1}, 2));
    assertEquals(-1, dp.minCostMergingStones(new int[] {3, 2, 4, 1}, 3));
  }
}
