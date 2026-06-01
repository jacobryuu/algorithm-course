package algo.mst;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/** Minimum spanning tree exercises solved with Prim's algorithm. */
public class PrimMST {

  /**
   * Computes the total MST weight for an undirected weighted graph.
   *
   * <p>If the graph is disconnected, the method returns {@code -1}.
   *
   * @param n number of vertices
   * @param edges undirected weighted edges {@code [u, v, w]}
   * @return total MST weight or {@code -1}
   */
  public int primMSTWeight(int n, int[][] edges) {
    Result result = runPrim(n, edges);
    return result.connected ? result.weight : -1;
  }

  /**
   * Returns the edges chosen by Prim's algorithm.
   *
   * @param n number of vertices
   * @param edges undirected weighted edges
   * @return chosen MST edges, or an empty matrix if the graph is disconnected
   */
  public int[][] primMSTEdges(int n, int[][] edges) {
    Result result = runPrim(n, edges);
    return result.connected ? result.edges.toArray(new int[0][]) : new int[0][0];
  }

  private Result runPrim(int n, int[][] edges) {
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    for (int[] edge : edges) {
      graph.get(edge[0]).add(new int[] {edge[1], edge[2]});
      graph.get(edge[1]).add(new int[] {edge[0], edge[2]});
    }
    boolean[] visited = new boolean[n];
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
    pq.offer(new int[] {-1, 0, 0});
    int weight = 0;
    int seen = 0;
    List<int[]> chosen = new ArrayList<>();
    while (!pq.isEmpty()) {
      int[] state = pq.poll();
      int parent = state[0];
      int node = state[1];
      int edgeWeight = state[2];
      if (visited[node]) {
        continue;
      }
      visited[node] = true;
      seen++;
      weight += edgeWeight;
      if (parent != -1) {
        chosen.add(new int[] {parent, node, edgeWeight});
      }
      for (int[] next : graph.get(node)) {
        if (!visited[next[0]]) {
          pq.offer(new int[] {node, next[0], next[1]});
        }
      }
    }
    return new Result(weight, chosen, seen == n);
  }

  private record Result(int weight, List<int[]> edges, boolean connected) {}
}
