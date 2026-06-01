package algo.shortestpath;

import java.util.Arrays;

/** Bellman-Ford exercises for graphs with possibly negative edge weights. */
public class BellmanFord {

  /**
   * Computes shortest paths from {@code src} even when edges may have negative weights.
   *
   * <p>Unreachable vertices receive {@link Integer#MAX_VALUE}. Vertices whose distance is undefined
   * because a reachable negative cycle can influence them receive {@link Integer#MIN_VALUE}.
   *
   * @param n number of vertices
   * @param edges directed weighted edges {@code [u, v, w]}
   * @param src source vertex
   * @return shortest path labels with special sentinels for unreachable and negative-cycle-affected
   *     nodes
   */
  public int[] bellmanFord(int n, int[][] edges, int src) {
    int inf = Integer.MAX_VALUE / 4;
    int[] dist = new int[n];
    Arrays.fill(dist, inf);
    dist[src] = 0;
    for (int i = 0; i < n - 1; i++) {
      boolean changed = false;
      for (int[] edge : edges) {
        int u = edge[0];
        int v = edge[1];
        int w = edge[2];
        if (dist[u] != inf && dist[u] + w < dist[v]) {
          dist[v] = dist[u] + w;
          changed = true;
        }
      }
      if (!changed) {
        break;
      }
    }

    boolean[] negative = new boolean[n];
    for (int[] edge : edges) {
      int u = edge[0];
      int v = edge[1];
      int w = edge[2];
      if (dist[u] != inf && dist[u] + w < dist[v]) {
        negative[v] = true;
      }
      if (negative[u]) {
        negative[v] = true;
      }
    }
    for (int i = 0; i < n - 1; i++) {
      for (int[] edge : edges) {
        if (negative[edge[0]]) {
          negative[edge[1]] = true;
        }
      }
    }

    for (int i = 0; i < n; i++) {
      if (negative[i]) {
        dist[i] = Integer.MIN_VALUE;
      } else if (dist[i] == inf) {
        dist[i] = Integer.MAX_VALUE;
      }
    }
    return dist;
  }

  /**
   * Detects whether the graph contains any negative cycle.
   *
   * <p>The method conceptually adds a super-source connected to every node with a zero-weight edge,
   * so cycles in any component are discoverable.
   *
   * @param n number of vertices
   * @param edges directed weighted edges
   * @return {@code true} if some negative cycle exists
   */
  public boolean hasNegativeCycle(int n, int[][] edges) {
    int[] dist = new int[n];
    Arrays.fill(dist, 0);
    for (int i = 0; i < n - 1; i++) {
      for (int[] edge : edges) {
        if (dist[edge[0]] + edge[2] < dist[edge[1]]) {
          dist[edge[1]] = dist[edge[0]] + edge[2];
        }
      }
    }
    for (int[] edge : edges) {
      if (dist[edge[0]] + edge[2] < dist[edge[1]]) {
        return true;
      }
    }
    return false;
  }

  /**
   * LeetCode 787 variant using bounded relaxations.
   *
   * @param n number of cities
   * @param flights directed flights {@code [from, to, price]}
   * @param src source city
   * @param dst destination city
   * @param k maximum number of stops
   * @return cheapest price or {@code -1}
   */
  public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
    int inf = Integer.MAX_VALUE / 4;
    int[] dist = new int[n];
    Arrays.fill(dist, inf);
    dist[src] = 0;
    for (int i = 0; i <= k; i++) {
      int[] next = Arrays.copyOf(dist, n);
      for (int[] flight : flights) {
        if (dist[flight[0]] != inf && dist[flight[0]] + flight[2] < next[flight[1]]) {
          next[flight[1]] = dist[flight[0]] + flight[2];
        }
      }
      dist = next;
    }
    return dist[dst] == inf ? -1 : dist[dst];
  }
}
