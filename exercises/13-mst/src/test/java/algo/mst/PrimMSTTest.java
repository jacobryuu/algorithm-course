package algo.mst;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimMSTTest {

  private final PrimMST prim = new PrimMST();

  @Test
  void computesMstUsingPriorityQueue() {
    int[][] edges = {{0, 1, 1}, {1, 2, 2}, {0, 2, 3}, {1, 3, 4}, {2, 3, 5}};
    assertEquals(7, prim.primMSTWeight(4, edges));
    assertEquals(3, prim.primMSTEdges(4, edges).length);
  }
}
