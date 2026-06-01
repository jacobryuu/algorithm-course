package algo.unionfind;

public class UnionFindImpl {
  private final int[] parent;
  private final int[] rank;
  private int components;

  public UnionFindImpl(int n) {
    if (n < 0) {
      throw new IllegalArgumentException("n must be non-negative");
    }
    this.parent = new int[n];
    this.rank = new int[n];
    this.components = n;
    for (int i = 0; i < n; i++) {
      parent[i] = i;
    }
  }

  public int find(int a) {
    validate(a);
    if (parent[a] != a) {
      parent[a] = find(parent[a]);
    }
    return parent[a];
  }

  public void union(int a, int b) {
    int rootA = find(a);
    int rootB = find(b);
    if (rootA == rootB) {
      return;
    }
    if (rank[rootA] < rank[rootB]) {
      parent[rootA] = rootB;
    } else if (rank[rootA] > rank[rootB]) {
      parent[rootB] = rootA;
    } else {
      parent[rootB] = rootA;
      rank[rootA]++;
    }
    components--;
  }

  public boolean connected(int a, int b) {
    return find(a) == find(b);
  }

  public int componentCount() {
    return components;
  }

  private void validate(int a) {
    if (a < 0 || a >= parent.length) {
      throw new IllegalArgumentException("index out of bounds");
    }
  }
}
