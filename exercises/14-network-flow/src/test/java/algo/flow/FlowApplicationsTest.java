package algo.flow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FlowApplicationsTest {

  private final FlowApplications applications = new FlowApplications();

  @Test
  void matchesBipartiteGraphOptimally() {
    int[][] edges = {{0, 0}, {0, 1}, {1, 1}, {1, 2}, {2, 0}};
    assertEquals(3, applications.maxBipartiteMatching(3, 3, edges));
  }

  @Test
  void projectSchedulingUsesCriticalPathLength() {
    int[] tasks = {3, 2, 4, 1};
    int[][] deps = {{0, 2}, {1, 2}, {2, 3}};
    assertTrue(applications.canFinishProjects(tasks, deps, 8));
    assertFalse(applications.canFinishProjects(tasks, deps, 7));
    assertFalse(applications.canFinishProjects(tasks, new int[][] {{0, 1}, {1, 0}}, 10));
  }
}
