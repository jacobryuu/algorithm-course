package algo.unionfind;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class UnionFindApplicationsTest {
  private final UnionFindApplications applications = new UnionFindApplications();

  @Test
  void findsRedundantConnection() {
    assertArrayEquals(
        new int[] {2, 3},
        applications.findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}}));
  }

  @Test
  void mergesAccounts() {
    String[] merged =
        applications.accountsMerge(
            List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com")));
    assertArrayEquals(
        new String[] {
          "John,john00@mail.com,john_newyork@mail.com,johnsmith@mail.com",
          "John,johnnybravo@mail.com",
          "Mary,mary@mail.com"
        },
        merged);
  }

  @Test
  void computesNetworkConnectivityOperations() {
    assertEquals(1, applications.makeConnected(4, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
    assertEquals(-1, applications.makeConnected(6, new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}}));
  }

  @Test
  void solvesSwimInRisingWater() {
    assertEquals(3, applications.swimInWater(new int[][] {{0, 2}, {1, 3}}));
  }

  @Test
  void countsSimilarStringGroups() {
    assertEquals(2, applications.numSimilarGroups(new String[] {"tars", "rats", "arts", "star"}));
  }
}
