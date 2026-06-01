package algo.complexity.theory;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApproximationAlgorithmsTest {
  private final ApproximationAlgorithms algorithms = new ApproximationAlgorithms();

  @Test
  void approximatesVertexCoverAndKnapsack() {
    assertArrayEquals(
        new int[] {0, 1, 2, 3},
        algorithms.vertexCoverApprox(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}));
    assertEquals(
        220.0,
        algorithms.knapsackFPTAS(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50, 0.25));
  }
}
