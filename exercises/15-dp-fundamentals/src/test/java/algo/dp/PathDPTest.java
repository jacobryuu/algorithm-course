package algo.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PathDPTest {

  private final PathDP dp = new PathDP();

  @Test
  void solvesGridCountingAndOptimizationProblems() {
    assertEquals(7, dp.minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    assertEquals(28, dp.uniquePaths(3, 7));
  }

  @Test
  void computesLargestSquareAndRectangleOfOnes() {
    char[][] matrix = {
      {'1', '0', '1', '0', '0'},
      {'1', '0', '1', '1', '1'},
      {'1', '1', '1', '1', '1'},
      {'1', '0', '0', '1', '0'}
    };
    assertEquals(4, dp.maximalSquare(matrix));
    assertEquals(6, dp.maximalRectangle(matrix));
  }
}
