package algo.shortestpath;

import java.util.Arrays;

/** All-pairs shortest path exercises using Floyd-Warshall style dynamic programming. */
public class FloydWarshall {
  private static final int INF = 1_000_000_000;

  /**
   * Computes all-pairs shortest paths for a directed weighted graph.
   *
   * <p>Unreachable pairs receive a large sentinel value ({@code 1_000_000_000}).
   *
   * @param n number of vertices
   * @param edges directed weighted edges {@code [u, v, w]}
   * @return distance matrix
   */
  public int[][] floydWarshall(int n, int[][] edges) {
    int[][] dist = new int[n][n];
    for (int i = 0; i < n; i++) {
      Arrays.fill(dist[i], INF);
      dist[i][i] = 0;
    }
    for (int[] edge : edges) {
      dist[edge[0]][edge[1]] = Math.min(dist[edge[0]][edge[1]], edge[2]);
    }
    for (int k = 0; k < n; k++) {
      for (int i = 0; i < n; i++) {
        if (dist[i][k] == INF) {
          continue;
        }
        for (int j = 0; j < n; j++) {
          if (dist[k][j] == INF) {
            continue;
          }
          dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
        }
      }
    }
    return dist;
  }

  /**
   * Finds the city with the smallest number of reachable neighbors within a distance threshold.
   *
   * <p>Input edges are undirected weighted edges. Ties are broken by choosing the largest city
   * index.
   *
   * @param n number of cities
   * @param edges undirected weighted edges
   * @param threshold inclusive distance threshold
   * @return best city index
   */
  public int findCityWithSmallestNeighborhood(int n, int[][] edges, int threshold) {
    int[][] dist = new int[n][n];
    for (int i = 0; i < n; i++) {
      Arrays.fill(dist[i], INF);
      dist[i][i] = 0;
    }
    for (int[] edge : edges) {
      dist[edge[0]][edge[1]] = Math.min(dist[edge[0]][edge[1]], edge[2]);
      dist[edge[1]][edge[0]] = Math.min(dist[edge[1]][edge[0]], edge[2]);
    }
    for (int k = 0; k < n; k++) {
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
          if (dist[i][k] < INF && dist[k][j] < INF) {
            dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
          }
        }
      }
    }
    int bestCity = -1;
    int bestCount = Integer.MAX_VALUE;
    for (int i = 0; i < n; i++) {
      int count = 0;
      for (int j = 0; j < n; j++) {
        if (i != j && dist[i][j] <= threshold) {
          count++;
        }
      }
      if (count <= bestCount) {
        bestCount = count;
        bestCity = i;
      }
    }
    return bestCity;
  }

  /**
   * Determines whether every node can reach every other node.
   *
   * <p>The graph is treated as directed. This is equivalent to checking whether the transitive
   * closure is all true.
   *
   * @param n number of vertices
   * @param edges directed edges, weights ignored if present
   * @return {@code true} if the graph is strongly connected
   */
  public boolean canReachAllNodes(int n, int[][] edges) {
    boolean[][] reach = new boolean[n][n];
    for (int i = 0; i < n; i++) {
      reach[i][i] = true;
    }
    for (int[] edge : edges) {
      reach[edge[0]][edge[1]] = true;
    }
    for (int k = 0; k < n; k++) {
      for (int i = 0; i < n; i++) {
        if (!reach[i][k]) {
          continue;
        }
        for (int j = 0; j < n; j++) {
          reach[i][j] = reach[i][j] || (reach[i][k] && reach[k][j]);
        }
      }
    }
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        if (!reach[i][j]) {
          return false;
        }
      }
    }
    return true;
  }
}
