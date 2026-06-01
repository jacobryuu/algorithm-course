package algo.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * Core breadth-first and depth-first traversal routines for directed graphs.
 *
 * <p>Vertices are labeled {@code 0..adjList.length-1}. The adjacency list stores outgoing
 * neighbors. All traversals ignore invalid starting vertices and return an empty result in that
 * case.
 */
public class GraphTraversal {

  /**
   * Performs a breadth-first traversal from {@code start}.
   *
   * <p>Example: for edges {@code 0->1, 0->2, 1->3, 2->3}, BFS from {@code 0} returns {@code [0, 1,
   * 2, 3]}.
   *
   * @param adjList adjacency list representation of the graph
   * @param start starting vertex
   * @return vertices in visitation order
   */
  public List<Integer> bfs(int[][] adjList, int start) {
    if (adjList == null || start < 0 || start >= adjList.length) {
      return Collections.emptyList();
    }
    List<Integer> order = new ArrayList<>();
    boolean[] visited = new boolean[adjList.length];
    Deque<Integer> queue = new ArrayDeque<>();
    visited[start] = true;
    queue.offer(start);
    while (!queue.isEmpty()) {
      int node = queue.poll();
      order.add(node);
      if (adjList[node] == null) {
        continue;
      }
      for (int next : adjList[node]) {
        if (next >= 0 && next < adjList.length && !visited[next]) {
          visited[next] = true;
          queue.offer(next);
        }
      }
    }
    return order;
  }

  /**
   * Performs an iterative depth-first traversal from {@code start} using an explicit stack.
   *
   * <p>Neighbors are pushed in reverse order so traversal respects the order stored in the
   * adjacency list when possible.
   *
   * @param adjList adjacency list representation of the graph
   * @param start starting vertex
   * @return vertices in visitation order
   */
  public List<Integer> dfs(int[][] adjList, int start) {
    if (adjList == null || start < 0 || start >= adjList.length) {
      return Collections.emptyList();
    }
    List<Integer> order = new ArrayList<>();
    boolean[] visited = new boolean[adjList.length];
    Deque<Integer> stack = new ArrayDeque<>();
    stack.push(start);
    while (!stack.isEmpty()) {
      int node = stack.pop();
      if (visited[node]) {
        continue;
      }
      visited[node] = true;
      order.add(node);
      if (adjList[node] == null) {
        continue;
      }
      for (int i = adjList[node].length - 1; i >= 0; i--) {
        int next = adjList[node][i];
        if (next >= 0 && next < adjList.length && !visited[next]) {
          stack.push(next);
        }
      }
    }
    return order;
  }

  /**
   * Computes a topological ordering of a directed acyclic graph using Kahn's algorithm.
   *
   * <p>Input edges are directed pairs {@code [from, to]}. If the graph contains a cycle, an empty
   * list is returned.
   *
   * @param n number of vertices labeled {@code 0..n-1}
   * @param edges directed edges
   * @return a valid topological order, or an empty list when no such order exists
   */
  public List<Integer> topologicalSort(int n, int[][] edges) {
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    int[] indegree = new int[n];
    if (edges != null) {
      for (int[] edge : edges) {
        if (edge == null || edge.length < 2) {
          continue;
        }
        graph.get(edge[0]).add(edge[1]);
        indegree[edge[1]]++;
      }
    }

    Deque<Integer> queue = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
      if (indegree[i] == 0) {
        queue.offer(i);
      }
    }

    List<Integer> order = new ArrayList<>();
    while (!queue.isEmpty()) {
      int node = queue.poll();
      order.add(node);
      for (int next : graph.get(node)) {
        if (--indegree[next] == 0) {
          queue.offer(next);
        }
      }
    }
    return order.size() == n ? order : Collections.emptyList();
  }

  /**
   * Detects whether a directed graph contains a cycle.
   *
   * @param n number of vertices labeled {@code 0..n-1}
   * @param edges directed edges {@code [from, to]}
   * @return {@code true} if the graph contains a directed cycle
   */
  public boolean hasCycle(int n, int[][] edges) {
    return topologicalSort(n, edges).size() != n;
  }
}
