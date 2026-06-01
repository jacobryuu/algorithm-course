package algo.shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/** Dijkstra-based shortest path exercises for non-negative edge weights. */
public class Dijkstra {

  /**
   * Computes shortest distances from a single source in a directed weighted graph.
   *
   * <p>Each edge is {@code [from, to, weight]}. Unreachable vertices receive {@link
   * Integer#MAX_VALUE}.
   *
   * @param n number of vertices
   * @param edges directed weighted edges with non-negative weights
   * @param src source vertex
   * @return shortest path distances from {@code src}
   */
  public int[] dijkstra(int n, int[][] edges, int src) {
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    if (edges != null) {
      for (int[] edge : edges) {
        graph.get(edge[0]).add(new int[] {edge[1], edge[2]});
      }
    }
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
    dist[src] = 0;
    pq.offer(new int[] {src, 0});
    while (!pq.isEmpty()) {
      int[] current = pq.poll();
      int node = current[0];
      int d = current[1];
      if (d != dist[node]) {
        continue;
      }
      for (int[] edge : graph.get(node)) {
        int next = edge[0];
        int candidate = d + edge[1];
        if (candidate < dist[next]) {
          dist[next] = candidate;
          pq.offer(new int[] {next, candidate});
        }
      }
    }
    return dist;
  }

  /**
   * Returns the time required for all nodes to receive a signal in a directed network.
   *
   * <p>Nodes in {@code times} are 1-indexed as in LeetCode 743.
   *
   * @param times directed edges {@code [u, v, w]}
   * @param n number of vertices labeled {@code 1..n}
   * @param k starting vertex
   * @return maximum shortest-path distance, or {@code -1} if some node is unreachable
   */
  public int networkDelayTime(int[][] times, int n, int k) {
    int[][] zeroBased = new int[times.length][3];
    for (int i = 0; i < times.length; i++) {
      zeroBased[i] = new int[] {times[i][0] - 1, times[i][1] - 1, times[i][2]};
    }
    int[] dist = dijkstra(n, zeroBased, k - 1);
    int answer = 0;
    for (int d : dist) {
      if (d == Integer.MAX_VALUE) {
        return -1;
      }
      answer = Math.max(answer, d);
    }
    return answer;
  }

  /**
   * Finds the cheapest flight from {@code src} to {@code dst} using at most {@code k} stops.
   *
   * <p>The implementation uses the classic dynamic-programming Bellman-Ford relaxation for exactly
   * {@code k+1} edges.
   *
   * @param n number of cities
   * @param flights directed flights {@code [from, to, price]}
   * @param src source city
   * @param dst destination city
   * @param k maximum number of intermediate stops
   * @return cheapest reachable price, or {@code -1}
   */
  public int cheapestFlightsWithinKStops(int n, int[][] flights, int src, int dst, int k) {
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE / 4);
    dist[src] = 0;
    for (int i = 0; i <= k; i++) {
      int[] next = Arrays.copyOf(dist, n);
      for (int[] flight : flights) {
        if (dist[flight[0]] + flight[2] < next[flight[1]]) {
          next[flight[1]] = dist[flight[0]] + flight[2];
        }
      }
      dist = next;
    }
    return dist[dst] >= Integer.MAX_VALUE / 4 ? -1 : dist[dst];
  }

  /**
   * Solves the rising water problem by treating each grid cell as a vertex with cost equal to the
   * maximum elevation seen so far.
   *
   * @param grid elevation map
   * @return minimum time required to reach the bottom-right corner
   */
  public int swimInRisingWater(int[][] grid) {
    int n = grid.length;
    boolean[][] visited = new boolean[n][n];
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
    pq.offer(new int[] {0, 0, grid[0][0]});
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    while (!pq.isEmpty()) {
      int[] state = pq.poll();
      int r = state[0];
      int c = state[1];
      int cost = state[2];
      if (visited[r][c]) {
        continue;
      }
      visited[r][c] = true;
      if (r == n - 1 && c == n - 1) {
        return cost;
      }
      for (int[] dir : dirs) {
        int nr = r + dir[0];
        int nc = c + dir[1];
        if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
          pq.offer(new int[] {nr, nc, Math.max(cost, grid[nr][nc])});
        }
      }
    }
    return -1;
  }
}
