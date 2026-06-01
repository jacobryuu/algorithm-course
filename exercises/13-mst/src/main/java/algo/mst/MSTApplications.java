package algo.mst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** MST applications such as edge classification and infrastructure planning. */
public class MSTApplications {

  /**
   * Classifies each edge as critical, pseudo-critical, or irrelevant for MST construction.
   *
   * <p>The result array matches the input edge order and uses the encoding:
   *
   * <ul>
   *   <li>{@code 2} = critical edge
   *   <li>{@code 1} = pseudo-critical edge
   *   <li>{@code 0} = neither
   * </ul>
   *
   * @param n number of vertices
   * @param edges undirected weighted edges {@code [u, v, w]}
   * @return classification array in input order
   */
  public int[] findCriticalEdges(int n, int[][] edges) {
    int m = edges.length;
    int[][] extended = new int[m][4];
    for (int i = 0; i < m; i++) {
      extended[i] = new int[] {edges[i][0], edges[i][1], edges[i][2], i};
    }
    Arrays.sort(extended, (a, b) -> Integer.compare(a[2], b[2]));
    int base = mstWeight(n, extended, -1, -1);
    int[] result = new int[m];
    for (int i = 0; i < m; i++) {
      int idx = extended[i][3];
      if (mstWeight(n, extended, idx, -1) > base) {
        result[idx] = 2;
      } else if (mstWeight(n, extended, -1, idx) == base) {
        result[idx] = 1;
      }
    }
    return result;
  }

  private int mstWeight(int n, int[][] edges, int skipIndex, int forceIndex) {
    UnionFind uf = new UnionFind(n);
    int total = 0;
    int used = 0;
    if (forceIndex != -1) {
      for (int[] edge : edges) {
        if (edge[3] == forceIndex && uf.union(edge[0], edge[1])) {
          total += edge[2];
          used++;
          break;
        }
      }
    }
    for (int[] edge : edges) {
      if (edge[3] == skipIndex || edge[3] == forceIndex) {
        continue;
      }
      if (uf.union(edge[0], edge[1])) {
        total += edge[2];
        used++;
      }
    }
    return used == n - 1 ? total : Integer.MAX_VALUE / 4;
  }

  /**
   * Computes an optimal water distribution network using a virtual well vertex {@code 0}.
   *
   * <p>The returned edge list contains the selected MST connections. A pair {@code [0, i]} means a
   * well is built directly for house {@code i}. Pipe endpoints use the original 1-based house
   * labels.
   *
   * @param n number of houses labeled {@code 1..n}
   * @param wells cost of building a well at each house
   * @param pipes available pipes {@code [house1, house2, cost]}
   * @return chosen MST connections as pairs {@code [u, v]}
   */
  public int[][] optimumWaterDistribution(int n, int[] wells, int[][] pipes) {
    List<int[]> edges = new ArrayList<>();
    for (int i = 0; i < wells.length; i++) {
      edges.add(new int[] {0, i + 1, wells[i]});
    }
    edges.addAll(Arrays.asList(pipes));
    edges.sort((a, b) -> Integer.compare(a[2], b[2]));
    UnionFind uf = new UnionFind(n + 1);
    List<int[]> chosen = new ArrayList<>();
    for (int[] edge : edges) {
      if (uf.union(edge[0], edge[1])) {
        chosen.add(new int[] {edge[0], edge[1]});
        if (chosen.size() == n) {
          break;
        }
      }
    }
    return chosen.size() == n ? chosen.toArray(new int[0][]) : new int[0][0];
  }

  private static final class UnionFind {
    private final int[] parent;
    private final int[] rank;

    private UnionFind(int n) {
      parent = new int[n];
      rank = new int[n];
      for (int i = 0; i < n; i++) {
        parent[i] = i;
      }
    }

    private int find(int x) {
      if (parent[x] != x) {
        parent[x] = find(parent[x]);
      }
      return parent[x];
    }

    private boolean union(int a, int b) {
      int pa = find(a);
      int pb = find(b);
      if (pa == pb) {
        return false;
      }
      if (rank[pa] < rank[pb]) {
        parent[pa] = pb;
      } else if (rank[pa] > rank[pb]) {
        parent[pb] = pa;
      } else {
        parent[pb] = pa;
        rank[pa]++;
      }
      return true;
    }
  }
}
