package algo.shortestpath;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DijkstraTest {

  private final Dijkstra dijkstra = new Dijkstra();

  @Test
  void computesSingleSourceShortestPaths() {
    int[][] edges = {
      {0, 1, 4},
      {0, 2, 1},
      {2, 1, 2},
      {1, 3, 1},
      {2, 3, 5}
    };
    assertArrayEquals(new int[] {0, 3, 1, 4}, dijkstra.dijkstra(4, edges, 0));
  }

  @Test
  void solvesStandardLeetCodeVariants() {
    assertEquals(2, dijkstra.networkDelayTime(new int[][] {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2));
    assertEquals(
        200,
        dijkstra.cheapestFlightsWithinKStops(
            3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1));
  }

  @Test
  void swimInRisingWaterUsesMinimaxPath() {
    assertEquals(3, dijkstra.swimInRisingWater(new int[][] {{0, 2}, {1, 3}}));
  }
}
