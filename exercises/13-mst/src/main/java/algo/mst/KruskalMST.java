package algo.mst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Minimum spanning tree exercises based on Kruskal's algorithm and Union-Find. */
public class KruskalMST {

  /**
   * Computes the total weight of a minimum spanning tree in an undirected weighted graph.
   *
   * <p>Edges are {@code [u, v, w]}. If the graph is disconnected, the method returns {@code -1}.
   *
   * @param n number of vertices
   * @param edges undirected weighted edges
   * @return MST total weight or {@code -1}
   */
  public int kruskalMSTWeight(int n, int[][] edges) {
    int[][] sorted = Arrays.stream(edges).map(int[]::clone).toArray(int[][]::new);
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));
    UnionFind uf = new UnionFind(n);
    int weight = 0;
    int used = 0;
    for (int[] edge : sorted) {
      if (uf.union(edge[0], edge[1])) {
        weight += edge[2];
        used++;
        if (used == n - 1) {
          return weight;
        }
      }
    }
    return n <= 1 ? 0 : -1;
  }

  /**
   * Returns the edges selected by Kruskal's algorithm.
   *
   * <p>The returned matrix has {@code n-1} rows when an MST exists. If the graph is disconnected,
   * an empty matrix is returned.
   *
   * @param n number of vertices
   * @param edges undirected weighted edges
   * @return MST edge set in the order chosen by Kruskal
   */
  public int[][] kruskalMSTEdges(int n, int[][] edges) {
    int[][] sorted = Arrays.stream(edges).map(int[]::clone).toArray(int[][]::new);
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));
    UnionFind uf = new UnionFind(n);
    List<int[]> chosen = new ArrayList<>();
    for (int[] edge : sorted) {
      if (uf.union(edge[0], edge[1])) {
        chosen.add(edge.clone());
        if (chosen.size() == n - 1) {
          break;
        }
      }
    }
    return chosen.size() == Math.max(0, n - 1) ? chosen.toArray(new int[0][]) : new int[0][0];
  }

  /**
   * Connects all points in the plane using Manhattan distance as edge weight.
   *
   * @param points points {@code [x, y]}
   * @return minimum total connection cost
   */
  public int minCostConnectPoints(int[][] points) {
    int n = points.length;
    List<int[]> edges = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        int cost = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
        edges.add(new int[] {i, j, cost});
      }
    }
    return kruskalMSTWeight(n, edges.toArray(new int[0][]));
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
