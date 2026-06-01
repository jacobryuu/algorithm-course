package algo.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Graph and grid problems commonly solved with BFS or DFS. */
public class GraphProblems {
  private static final int[][] DIRS4 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  private static final int[][] DIRS8 = {
    {1, 0}, {-1, 0}, {0, 1}, {0, -1},
    {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
  };

  /**
   * Counts connected components of land cells in a binary grid.
   *
   * <p>Cells containing {@code '1'} are land and connect orthogonally. Cells containing {@code '0'}
   * are water. The method mutates no input.
   *
   * @param grid binary grid
   * @return number of islands
   */
  public int numIslands(char[][] grid) {
    if (grid == null || grid.length == 0 || grid[0].length == 0) {
      return 0;
    }
    int rows = grid.length;
    int cols = grid[0].length;
    boolean[][] visited = new boolean[rows][cols];
    int islands = 0;
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (grid[r][c] == '1' && !visited[r][c]) {
          islands++;
          flood(grid, visited, r, c);
        }
      }
    }
    return islands;
  }

  private void flood(char[][] grid, boolean[][] visited, int startR, int startC) {
    Deque<int[]> stack = new ArrayDeque<>();
    stack.push(new int[] {startR, startC});
    visited[startR][startC] = true;
    while (!stack.isEmpty()) {
      int[] cell = stack.pop();
      for (int[] dir : DIRS4) {
        int nr = cell[0] + dir[0];
        int nc = cell[1] + dir[1];
        if (nr >= 0
            && nr < grid.length
            && nc >= 0
            && nc < grid[0].length
            && grid[nr][nc] == '1'
            && !visited[nr][nc]) {
          visited[nr][nc] = true;
          stack.push(new int[] {nr, nc});
        }
      }
    }
  }

  /**
   * Tests whether an undirected graph can be two-colored.
   *
   * <p>The graph uses the standard LeetCode adjacency-list format: {@code graph[u]} lists all
   * neighbors of {@code u}. Disconnected graphs are handled correctly.
   *
   * @param graph undirected graph
   * @return {@code true} if the graph is bipartite
   */
  public boolean isBipartite(int[][] graph) {
    int n = graph.length;
    int[] color = new int[n];
    for (int start = 0; start < n; start++) {
      if (color[start] != 0) {
        continue;
      }
      Deque<Integer> queue = new ArrayDeque<>();
      queue.offer(start);
      color[start] = 1;
      while (!queue.isEmpty()) {
        int node = queue.poll();
        for (int next : graph[node]) {
          if (color[next] == 0) {
            color[next] = -color[node];
            queue.offer(next);
          } else if (color[next] == color[node]) {
            return false;
          }
        }
      }
    }
    return true;
  }

  /**
   * Finds the shortest clear path from the top-left to the bottom-right corner of a binary matrix.
   *
   * <p>Movement is allowed in eight directions. Cells with value {@code 1} are blocked. If no path
   * exists, the method returns {@code -1}.
   *
   * @param grid square binary matrix
   * @return path length, or {@code -1}
   */
  public int shortestPathBinaryMatrix(int[][] grid) {
    int n = grid.length;
    if (n == 0 || grid[0].length == 0 || grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
      return -1;
    }
    Deque<int[]> queue = new ArrayDeque<>();
    boolean[][] visited = new boolean[n][n];
    queue.offer(new int[] {0, 0, 1});
    visited[0][0] = true;
    while (!queue.isEmpty()) {
      int[] state = queue.poll();
      int r = state[0];
      int c = state[1];
      int dist = state[2];
      if (r == n - 1 && c == n - 1) {
        return dist;
      }
      for (int[] dir : DIRS8) {
        int nr = r + dir[0];
        int nc = c + dir[1];
        if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0 && !visited[nr][nc]) {
          visited[nr][nc] = true;
          queue.offer(new int[] {nr, nc, dist + 1});
        }
      }
    }
    return -1;
  }

  /**
   * Enumerates every path from source {@code 0} to target {@code n-1} in a DAG.
   *
   * <p>Example: if {@code graph = [[1,2],[3],[3],[]]}, the result is {@code [[0,1,3],[0,2,3]]}.
   *
   * @param graph DAG adjacency list
   * @return all source-to-target paths in lexicographic DFS order
   */
  public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    path.add(0);
    dfsPaths(graph, 0, graph.length - 1, path, result);
    return result;
  }

  private void dfsPaths(
      int[][] graph, int node, int target, List<Integer> path, List<List<Integer>> result) {
    if (node == target) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int next : graph[node]) {
      path.add(next);
      dfsPaths(graph, next, target, path, result);
      path.remove(path.size() - 1);
    }
  }
}
