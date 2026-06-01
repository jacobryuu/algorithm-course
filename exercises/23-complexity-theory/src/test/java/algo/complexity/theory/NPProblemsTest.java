package algo.complexity.theory;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NPProblemsTest {
  private final NPProblems problems = new NPProblems();

  @Test
  void solvesSubsetSumAndSetCover() {
    assertTrue(problems.subsetSumExists(new int[] {3, 34, 4, 12, 5, 2}, 9));
    assertArrayEquals(
        new int[] {0, 2}, problems.greedySetCover(new int[][] {{0, 1}, {1, 2}, {2, 3}}, 4));
  }

  @Test
  void buildsExactAndGreedyTspTours() {
    int[][] dist = {
      {0, 10, 15, 20},
      {10, 0, 35, 25},
      {15, 35, 0, 30},
      {20, 25, 30, 0}
    };
    assertArrayEquals(new int[] {0, 2, 3, 1, 0}, problems.tspDPExact(dist));
    assertArrayEquals(new int[] {0, 1, 3, 2, 0}, problems.tspGreedyApprox(dist));
  }
}
