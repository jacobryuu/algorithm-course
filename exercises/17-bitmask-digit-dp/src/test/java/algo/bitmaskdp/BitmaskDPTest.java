package algo.bitmaskdp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BitmaskDPTest {

  private final BitmaskDP dp = new BitmaskDP();

  @Test
  void solvesSubsetOptimizationProblems() {
    int[][] dist = {
      {0, 1, 15, 6},
      {2, 0, 7, 3},
      {9, 6, 0, 12},
      {10, 4, 8, 0}
    };
    assertEquals(12, dp.shortestHamiltonianPath(dist));
    assertEquals(3, dp.minimumCostToAssignTasks(new int[] {1, 4, 6}, new int[] {2, 5, 7}));
  }

  @Test
  void countsEqualPartitionsWithoutDoubleCounting() {
    assertEquals(1, dp.countWaysPartition(new int[] {1, 5, 11, 5}));
    assertEquals(3, dp.countWaysPartition(new int[] {1, 1, 1, 1}));
  }
}
