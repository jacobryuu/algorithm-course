package algo.flow;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/** Maximum-flow algorithms on dense capacity-matrix graphs. */
public class MaxFlow {

  /**
   * Computes max flow with Ford-Fulkerson using DFS to find augmenting paths.
   *
   * <p>Capacities must be non-negative. The input matrix is not mutated.
   *
   * @param n number of vertices
   * @param capacity capacity matrix
   * @param src source vertex
   * @param sink sink vertex
   * @return maximum flow value
   */
  public int fordFulkerson(int n, int[][] capacity, int src, int sink) {
    int[][] residual = copy(capacity);
    int flow = 0;
    while (true) {
      boolean[] visited = new boolean[n];
      int pushed = dfsAugment(src, sink, Integer.MAX_VALUE, residual, visited);
      if (pushed == 0) {
        return flow;
      }
      flow += pushed;
    }
  }

  private int dfsAugment(int node, int sink, int bottleneck, int[][] residual, boolean[] visited) {
    if (node == sink) {
      return bottleneck;
    }
    visited[node] = true;
    for (int next = 0; next < residual.length; next++) {
      if (!visited[next] && residual[node][next] > 0) {
        int pushed =
            dfsAugment(next, sink, Math.min(bottleneck, residual[node][next]), residual, visited);
        if (pushed > 0) {
          residual[node][next] -= pushed;
          residual[next][node] += pushed;
          return pushed;
        }
      }
    }
    return 0;
  }

  /**
   * Computes max flow with Edmonds-Karp, which uses BFS shortest augmenting paths in the residual
   * graph.
   *
   * @param n number of vertices
   * @param capacity capacity matrix
   * @param src source vertex
   * @param sink sink vertex
   * @return maximum flow value
   */
  public int edmondsKarp(int n, int[][] capacity, int src, int sink) {
    int[][] residual = copy(capacity);
    int flow = 0;
    int[] parent = new int[n];
    while (bfs(src, sink, residual, parent)) {
      int bottleneck = Integer.MAX_VALUE;
      for (int v = sink; v != src; v = parent[v]) {
        bottleneck = Math.min(bottleneck, residual[parent[v]][v]);
      }
      for (int v = sink; v != src; v = parent[v]) {
        residual[parent[v]][v] -= bottleneck;
        residual[v][parent[v]] += bottleneck;
      }
      flow += bottleneck;
    }
    return flow;
  }

  private boolean bfs(int src, int sink, int[][] residual, int[] parent) {
    Arrays.fill(parent, -1);
    parent[src] = src;
    Deque<Integer> queue = new ArrayDeque<>();
    queue.offer(src);
    while (!queue.isEmpty()) {
      int node = queue.poll();
      for (int next = 0; next < residual.length; next++) {
        if (parent[next] == -1 && residual[node][next] > 0) {
          parent[next] = node;
          if (next == sink) {
            return true;
          }
          queue.offer(next);
        }
      }
    }
    return false;
  }

  /**
   * Computes max flow with Dinic's algorithm using level graphs and blocking flows.
   *
   * @param n number of vertices
   * @param capacity capacity matrix
   * @param src source vertex
   * @param sink sink vertex
   * @return maximum flow value
   */
  public int dinic(int n, int[][] capacity, int src, int sink) {
    int[][] residual = copy(capacity);
    List<List<Integer>> graph = buildResidualAdjacency(n, capacity);
    int flow = 0;
    int[] level = new int[n];
    while (buildLevelGraph(src, sink, residual, graph, level)) {
      int[] nextEdge = new int[n];
      int pushed;
      while ((pushed = sendFlow(src, sink, Integer.MAX_VALUE, residual, graph, level, nextEdge))
          > 0) {
        flow += pushed;
      }
    }
    return flow;
  }

  private List<List<Integer>> buildResidualAdjacency(int n, int[][] capacity) {
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        if (capacity[i][j] > 0 || capacity[j][i] > 0) {
          if (!graph.get(i).contains(j)) {
            graph.get(i).add(j);
          }
          if (!graph.get(j).contains(i)) {
            graph.get(j).add(i);
          }
        }
      }
    }
    return graph;
  }

  private boolean buildLevelGraph(
      int src, int sink, int[][] residual, List<List<Integer>> graph, int[] level) {
    Arrays.fill(level, -1);
    level[src] = 0;
    Deque<Integer> queue = new ArrayDeque<>();
    queue.offer(src);
    while (!queue.isEmpty()) {
      int node = queue.poll();
      for (int next : graph.get(node)) {
        if (level[next] == -1 && residual[node][next] > 0) {
          level[next] = level[node] + 1;
          queue.offer(next);
        }
      }
    }
    return level[sink] != -1;
  }

  private int sendFlow(
      int node,
      int sink,
      int flow,
      int[][] residual,
      List<List<Integer>> graph,
      int[] level,
      int[] nextEdge) {
    if (node == sink) {
      return flow;
    }
    List<Integer> neighbors = graph.get(node);
    for (; nextEdge[node] < neighbors.size(); nextEdge[node]++) {
      int next = neighbors.get(nextEdge[node]);
      if (level[next] == level[node] + 1 && residual[node][next] > 0) {
        int pushed =
            sendFlow(
                next, sink, Math.min(flow, residual[node][next]), residual, graph, level, nextEdge);
        if (pushed > 0) {
          residual[node][next] -= pushed;
          residual[next][node] += pushed;
          return pushed;
        }
      }
    }
    return 0;
  }

  private int[][] copy(int[][] matrix) {
    int[][] copy = new int[matrix.length][];
    for (int i = 0; i < matrix.length; i++) {
      copy[i] = matrix[i].clone();
    }
    return copy;
  }
}
