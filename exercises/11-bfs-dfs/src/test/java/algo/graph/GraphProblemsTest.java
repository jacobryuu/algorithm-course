package algo.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GraphProblemsTest {

  private final GraphProblems problems = new GraphProblems();

  @Test
  void countsIslandsAcrossDisconnectedLandMasses() {
    char[][] grid = {
      {'1', '1', '0', '0', '0'},
      {'1', '1', '0', '0', '0'},
      {'0', '0', '1', '0', '0'},
      {'0', '0', '0', '1', '1'}
    };
    assertEquals(3, problems.numIslands(grid));
  }

  @Test
  void bipartiteCheckHandlesPositiveAndNegativeCases() {
    assertTrue(problems.isBipartite(new int[][] {{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
    assertFalse(problems.isBipartite(new int[][] {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));
  }

  @Test
  void shortestPathBinaryMatrixUsesEightDirections() {
    assertEquals(2, problems.shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}}));
  }

  @Test
  void allPathsEnumeratesDagPaths() {
    List<List<Integer>> expected = List.of(List.of(0, 1, 3), List.of(0, 2, 3));
    assertIterableEquals(
        expected, problems.allPathsSourceTarget(new int[][] {{1, 2}, {3}, {3}, {}}));
  }
}
