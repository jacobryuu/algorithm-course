package algo.shortestpath;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FloydWarshallTest {

  private final FloydWarshall floydWarshall = new FloydWarshall();

  @Test
  void computesAllPairsShortestPaths() {
    int[][] dist =
        floydWarshall.floydWarshall(
            4,
            new int[][] {
              {0, 1, 5},
              {0, 3, 10},
              {1, 2, 3},
              {2, 3, 1}
            });
    assertEquals(9, dist[0][3]);
    assertEquals(4, dist[1][3]);
    assertEquals(1_000_000_000, dist[3][0]);
  }

  @Test
  void solvesNeighborhoodThresholdProblem() {
    assertEquals(
        3,
        floydWarshall.findCityWithSmallestNeighborhood(
            4, new int[][] {{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4));
  }

  @Test
  void transitiveClosureChecksStrongConnectivity() {
    assertTrue(floydWarshall.canReachAllNodes(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
    assertFalse(floydWarshall.canReachAllNodes(3, new int[][] {{0, 1}, {1, 2}}));
  }
}
