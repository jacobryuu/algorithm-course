package algo.flow;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Applications of max flow and DAG scheduling. */
public class FlowApplications {

  /**
   * Computes the maximum cardinality matching in a bipartite graph.
   *
   * <p>Left-side vertices are {@code 0..n-1}; right-side vertices are {@code 0..m-1}. Each edge is
   * {@code [leftVertex, rightVertex]}.
   *
   * @param n number of left vertices
   * @param m number of right vertices
   * @param edges bipartite edges
   * @return maximum number of matched pairs
   */
  public int maxBipartiteMatching(int n, int m, int[][] edges) {
    int totalNodes = n + m + 2;
    int src = n + m;
    int sink = n + m + 1;
    int[][] capacity = new int[totalNodes][totalNodes];
    for (int i = 0; i < n; i++) {
      capacity[src][i] = 1;
    }
    for (int i = 0; i < m; i++) {
      capacity[n + i][sink] = 1;
    }
    for (int[] edge : edges) {
      capacity[edge[0]][n + edge[1]] = 1;
    }
    return new MaxFlow().edmondsKarp(totalNodes, capacity, src, sink);
  }

  /**
   * Determines whether a dependency-constrained project can finish within a given deadline.
   *
   * <p>Each task has a duration. Dependencies are directed pairs {@code [u, v]} meaning task {@code
   * u} must finish before task {@code v}} can start. Tasks may run in parallel whenever their
   * prerequisites are satisfied. The project is feasible iff the dependency graph is acyclic and
   * the critical-path length is at most {@code totalTime}.
   *
   * @param tasks task durations
   * @param dependencies precedence constraints
   * @param totalTime deadline for the entire project
   * @return {@code true} if the project can finish on time
   */
  public boolean canFinishProjects(int[] tasks, int[][] dependencies, int totalTime) {
    int n = tasks.length;
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    int[] indegree = new int[n];
    for (int[] dep : dependencies) {
      graph.get(dep[0]).add(dep[1]);
      indegree[dep[1]]++;
    }
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    int[] finish = new int[n];
    for (int i = 0; i < n; i++) {
      if (indegree[i] == 0) {
        finish[i] = tasks[i];
        queue.offer(i);
      }
    }
    int seen = 0;
    int answer = 0;
    while (!queue.isEmpty()) {
      int node = queue.poll();
      seen++;
      answer = Math.max(answer, finish[node]);
      for (int next : graph.get(node)) {
        finish[next] = Math.max(finish[next], finish[node] + tasks[next]);
        if (--indegree[next] == 0) {
          queue.offer(next);
        }
      }
    }
    return seen == n && answer <= totalTime;
  }
}
