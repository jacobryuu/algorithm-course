package algo.mst;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KruskalMSTTest {

  private final KruskalMST kruskal = new KruskalMST();

  @Test
  void computesMstWeightAndEdges() {
    int[][] edges = {{0, 1, 1}, {1, 2, 2}, {0, 2, 3}, {1, 3, 4}, {2, 3, 5}};
    assertEquals(7, kruskal.kruskalMSTWeight(4, edges));
    assertEquals(3, kruskal.kruskalMSTEdges(4, edges).length);
  }

  @Test
  void connectsPointsByManhattanDistance() {
    assertEquals(
        20, kruskal.minCostConnectPoints(new int[][] {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}));
  }
}
