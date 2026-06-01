package algo.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GraphTraversalTest {

  private final GraphTraversal traversal = new GraphTraversal();

  @Test
  void bfsAndDfsRespectGraphStructure() {
    int[][] graph = {
      {1, 2},
      {3},
      {3},
      {}
    };

    assertEquals(List.of(0, 1, 2, 3), traversal.bfs(graph, 0));
    assertEquals(List.of(0, 1, 3, 2), traversal.dfs(graph, 0));
  }

  @Test
  void topologicalSortProducesValidOrder() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};

    List<Integer> order = traversal.topologicalSort(4, edges);
    assertEquals(4, order.size());
    assertEquals(0, order.get(0));
    assertEquals(3, order.get(order.size() - 1));
    assertTrue(order.indexOf(1) < order.indexOf(3));
    assertTrue(order.indexOf(2) < order.indexOf(3));
  }

  @Test
  void cycleDetectionUsesTopologicalFailure() {
    assertTrue(traversal.hasCycle(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
    assertEquals(List.of(), traversal.topologicalSort(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}));
  }
}
