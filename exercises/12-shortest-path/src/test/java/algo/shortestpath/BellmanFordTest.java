package algo.shortestpath;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BellmanFordTest {

  private final BellmanFord bellmanFord = new BellmanFord();

  @Test
  void handlesNegativeEdgesWithoutCycles() {
    int[][] edges = {
      {0, 1, 4},
      {0, 2, 5},
      {1, 2, -2},
      {2, 3, 3}
    };
    assertArrayEquals(new int[] {0, 4, 2, 5}, bellmanFord.bellmanFord(4, edges, 0));
  }

  @Test
  void detectsNegativeCyclesAndBoundedFlightCosts() {
    assertTrue(bellmanFord.hasNegativeCycle(3, new int[][] {{0, 1, 1}, {1, 2, -1}, {2, 0, -1}}));
    assertEquals(
        200,
        bellmanFord.findCheapestPrice(
            3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1));
  }
}
