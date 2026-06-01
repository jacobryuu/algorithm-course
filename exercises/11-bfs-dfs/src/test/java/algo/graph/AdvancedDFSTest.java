package algo.graph;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdvancedDFSTest {

  private final AdvancedDFS advancedDFS = new AdvancedDFS();

  @Test
  void tarjanBridgeAlgorithmFindsCriticalConnection() {
    List<List<Integer>> connections =
        List.of(List.of(0, 1), List.of(1, 2), List.of(2, 0), List.of(1, 3));
    assertEquals(List.of(1, 3), advancedDFS.criticalConnections(4, connections));
  }

  @Test
  void articulationPointsAreReturnedInSortedOrder() {
    int[][] edges = {{0, 1}, {1, 2}, {1, 3}, {3, 4}};
    assertArrayEquals(new int[] {1, 3}, advancedDFS.findArticulationPoints(5, edges));
  }

  @Test
  void courseScheduleOrderProducesValidTopoSort() {
    int[] order = advancedDFS.courseScheduleOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}});
    assertEquals(4, order.length);
    assertTrue(indexOf(order, 0) < indexOf(order, 1));
    assertTrue(indexOf(order, 0) < indexOf(order, 2));
    assertTrue(indexOf(order, 1) < indexOf(order, 3));
    assertTrue(indexOf(order, 2) < indexOf(order, 3));
  }

  @Test
  void distinctIslandsUseTranslationInvariantSignature() {
    int[][] grid = {
      {1, 1, 0, 0, 0},
      {1, 0, 0, 0, 0},
      {0, 0, 0, 1, 1},
      {0, 0, 0, 1, 0},
      {1, 1, 0, 0, 0}
    };
    assertEquals(2, advancedDFS.numDistinctIslands(grid));
  }

  @Test
  void parallelEdgesAreNotFalselyReportedAsBridges() {
    // Two parallel edges between 0-1, plus a chain 1-2.
    // The 0-1 pair is 2-edge-connected, so only 1-2 is a real bridge.
    List<List<Integer>> connections = List.of(List.of(0, 1), List.of(0, 1), List.of(1, 2));
    assertEquals(List.of(1, 2), advancedDFS.criticalConnections(3, connections));
  }

  @Test
  void parallelEdgesDoNotCreateFalseArticulationPoints() {
    // 0==1 (two parallel edges) -- 1-2.
    // Vertex 1 IS a cut vertex (removes path to 2), but the parallel 0-1 edges
    // mean 0 stays connected even without vertex 1's other edges.
    // Removing vertex 1 disconnects 2, so {1} is correct.
    int[][] edges = {{0, 1}, {0, 1}, {1, 2}};
    assertArrayEquals(new int[] {1}, advancedDFS.findArticulationPoints(3, edges));
  }

  private int indexOf(int[] array, int value) {
    for (int i = 0; i < array.length; i++) {
      if (array[i] == value) {
        return i;
      }
    }
    return -1;
  }
}
