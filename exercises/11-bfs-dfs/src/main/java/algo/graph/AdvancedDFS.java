package algo.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Advanced DFS-based graph algorithms including Tarjan-style low-link routines. */
public class AdvancedDFS {

  /**
   * Finds all bridges in an undirected graph.
   *
   * <p>Because this exercise uses a flattened return type, each bridge {@code [u, v]} contributes
   * two entries to the answer. Pairs are sorted lexicographically and each pair is stored with
   * {@code u < v}. For example, a single bridge {@code [1, 3]} returns {@code [1, 3]}.
   *
   * @param n number of vertices
   * @param connections undirected edges
   * @return flattened bridge endpoints
   */
  public List<Integer> criticalConnections(int n, List<List<Integer>> connections) {
    // adjacency list stores [neighbor, edgeId] pairs
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    int edgeId = 0;
    for (List<Integer> edge : connections) {
      int u = edge.get(0);
      int v = edge.get(1);
      graph.get(u).add(new int[] {v, edgeId});
      graph.get(v).add(new int[] {u, edgeId});
      edgeId++;
    }
    int[] disc = new int[n];
    int[] low = new int[n];
    int[] time = {1};
    List<int[]> bridges = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      if (disc[i] == 0) {
        bridgeDfs(i, -1, graph, disc, low, time, bridges);
      }
    }
    bridges.sort(
        (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
    List<Integer> result = new ArrayList<>();
    for (int[] bridge : bridges) {
      result.add(bridge[0]);
      result.add(bridge[1]);
    }
    return result;
  }

  private void bridgeDfs(
      int node,
      int parentEdgeId,
      List<List<int[]>> graph,
      int[] disc,
      int[] low,
      int[] time,
      List<int[]> bridges) {
    disc[node] = low[node] = time[0]++;
    for (int[] entry : graph.get(node)) {
      int next = entry[0];
      int eid = entry[1];
      // Skip only the single edge we arrived on; parallel edges are processed normally.
      if (eid == parentEdgeId) {
        continue;
      }
      if (disc[next] == 0) {
        bridgeDfs(next, eid, graph, disc, low, time, bridges);
        low[node] = Math.min(low[node], low[next]);
        if (low[next] > disc[node]) {
          bridges.add(new int[] {Math.min(node, next), Math.max(node, next)});
        }
      } else {
        low[node] = Math.min(low[node], disc[next]);
      }
    }
  }

  /**
   * Finds all articulation points in an undirected graph.
   *
   * @param n number of vertices
   * @param edges undirected edges {@code [u, v]}
   * @return sorted articulation points
   */
  public int[] findArticulationPoints(int n, int[][] edges) {
    // adjacency list stores [neighbor, edgeId] pairs
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      graph.add(new ArrayList<>());
    }
    if (edges != null) {
      int eid = 0;
      for (int[] edge : edges) {
        int u = edge[0];
        int v = edge[1];
        graph.get(u).add(new int[] {v, eid});
        graph.get(v).add(new int[] {u, eid});
        eid++;
      }
    }
    int[] disc = new int[n];
    int[] low = new int[n];
    int[] time = {1};
    Set<Integer> articulation = new HashSet<>();
    for (int i = 0; i < n; i++) {
      if (disc[i] == 0) {
        articulationDfs(i, -1, graph, disc, low, time, articulation);
      }
    }
    return articulation.stream().sorted().mapToInt(Integer::intValue).toArray();
  }

  private void articulationDfs(
      int node,
      int parentEdgeId,
      List<List<int[]>> graph,
      int[] disc,
      int[] low,
      int[] time,
      Set<Integer> articulation) {
    disc[node] = low[node] = time[0]++;
    int childCount = 0;
    for (int[] entry : graph.get(node)) {
      int next = entry[0];
      int eid = entry[1];
      // Skip only the single traversed edge; parallel edges update low[] correctly.
      if (eid == parentEdgeId) {
        continue;
      }
      if (disc[next] == 0) {
        childCount++;
        articulationDfs(next, eid, graph, disc, low, time, articulation);
        low[node] = Math.min(low[node], low[next]);
        if (parentEdgeId != -1 && low[next] >= disc[node]) {
          articulation.add(node);
        }
      } else {
        low[node] = Math.min(low[node], disc[next]);
      }
    }
    if (parentEdgeId == -1 && childCount > 1) {
      articulation.add(node);
    }
  }

  /**
   * Produces a valid course ordering for prerequisite pairs {@code [course, prerequisite]}.
   *
   * <p>If the prerequisite graph contains a cycle, an empty array is returned.
   *
   * @param numCourses number of courses labeled {@code 0..numCourses-1}
   * @param prerequisites directed prerequisite edges
   * @return topological order or empty array if impossible
   */
  public int[] courseScheduleOrder(int numCourses, int[][] prerequisites) {
    List<List<Integer>> graph = new ArrayList<>();
    for (int i = 0; i < numCourses; i++) {
      graph.add(new ArrayList<>());
    }
    int[] indegree = new int[numCourses];
    for (int[] prereq : prerequisites) {
      int course = prereq[0];
      int req = prereq[1];
      graph.get(req).add(course);
      indegree[course]++;
    }
    Deque<Integer> queue = new ArrayDeque<>();
    for (int i = 0; i < numCourses; i++) {
      if (indegree[i] == 0) {
        queue.offer(i);
      }
    }
    int[] order = new int[numCourses];
    int idx = 0;
    while (!queue.isEmpty()) {
      int node = queue.poll();
      order[idx++] = node;
      for (int next : graph.get(node)) {
        if (--indegree[next] == 0) {
          queue.offer(next);
        }
      }
    }
    return idx == numCourses ? order : new int[0];
  }

  /**
   * Counts the number of distinct island shapes in a binary matrix.
   *
   * <p>Two islands are considered the same if one can be translated to the other. Rotation and
   * reflection are treated as different shapes.
   *
   * @param grid grid of {@code 0}s and {@code 1}s
   * @return number of distinct island signatures
   */
  public int numDistinctIslands(int[][] grid) {
    if (grid == null || grid.length == 0 || grid[0].length == 0) {
      return 0;
    }
    int rows = grid.length;
    int cols = grid[0].length;
    boolean[][] visited = new boolean[rows][cols];
    Set<String> shapes = new HashSet<>();
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (grid[r][c] == 1 && !visited[r][c]) {
          StringBuilder signature = new StringBuilder();
          islandDfs(grid, visited, r, c, 'S', signature);
          shapes.add(signature.toString());
        }
      }
    }
    return shapes.size();
  }

  private void islandDfs(
      int[][] grid, boolean[][] visited, int r, int c, char step, StringBuilder signature) {
    visited[r][c] = true;
    signature.append(step);
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    char[] names = {'D', 'U', 'R', 'L'};
    for (int i = 0; i < dirs.length; i++) {
      int nr = r + dirs[i][0];
      int nc = c + dirs[i][1];
      if (nr >= 0
          && nr < grid.length
          && nc >= 0
          && nc < grid[0].length
          && grid[nr][nc] == 1
          && !visited[nr][nc]) {
        islandDfs(grid, visited, nr, nc, names[i], signature);
      }
    }
    signature.append('B');
  }
}
