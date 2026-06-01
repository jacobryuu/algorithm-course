package algo.mst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class MSTApplicationsTest {

  private final MSTApplications applications = new MSTApplications();

  @Test
  void classifiesCriticalAndPseudoCriticalEdges() {
    int[][] edges = {
      {0, 1, 1},
      {1, 2, 1},
      {2, 3, 2},
      {0, 3, 2},
      {0, 4, 3},
      {3, 4, 3},
      {1, 4, 6}
    };
    assertArrayEquals(new int[] {2, 2, 1, 1, 1, 1, 0}, applications.findCriticalEdges(5, edges));
  }

  @Test
  void waterDistributionUsesVirtualWellEdges() {
    int[][] chosen =
        applications.optimumWaterDistribution(
            3, new int[] {1, 2, 2}, new int[][] {{1, 2, 1}, {2, 3, 1}});
    assertEquals(3, chosen.length);
    assertTrue(Arrays.stream(chosen).anyMatch(edge -> edge[0] == 0 && edge[1] == 1));
    assertTrue(Arrays.stream(chosen).anyMatch(edge -> edge[0] == 1 && edge[1] == 2));
    assertTrue(Arrays.stream(chosen).anyMatch(edge -> edge[0] == 2 && edge[1] == 3));
  }
}
