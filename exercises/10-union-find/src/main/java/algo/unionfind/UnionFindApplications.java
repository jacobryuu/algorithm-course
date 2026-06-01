package algo.unionfind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UnionFindApplications {
  public int[] findRedundantConnection(int[][] edges) {
    UnionFindImpl uf = new UnionFindImpl(edges.length + 1);
    for (int[] edge : edges) {
      if (uf.connected(edge[0], edge[1])) {
        return edge;
      }
      uf.union(edge[0], edge[1]);
    }
    return new int[0];
  }

  public String[] accountsMerge(List<List<String>> accounts) {
    int n = accounts.size();
    UnionFindImpl uf = new UnionFindImpl(n);
    Map<String, Integer> owner = new HashMap<>();
    for (int i = 0; i < n; i++) {
      List<String> account = accounts.get(i);
      for (int j = 1; j < account.size(); j++) {
        String email = account.get(j);
        Integer existing = owner.putIfAbsent(email, i);
        if (existing != null) {
          uf.union(i, existing);
        }
      }
    }
    Map<Integer, Set<String>> groupedEmails = new HashMap<>();
    for (Map.Entry<String, Integer> entry : owner.entrySet()) {
      int root = uf.find(entry.getValue());
      groupedEmails.computeIfAbsent(root, ignored -> new HashSet<>()).add(entry.getKey());
    }
    List<String> merged = new ArrayList<>();
    for (Map.Entry<Integer, Set<String>> entry : groupedEmails.entrySet()) {
      List<String> emails = new ArrayList<>(entry.getValue());
      Collections.sort(emails);
      merged.add(accounts.get(entry.getKey()).get(0) + "," + String.join(",", emails));
    }
    Collections.sort(merged);
    return merged.toArray(String[]::new);
  }

  public int makeConnected(int n, int[][] connections) {
    if (connections.length < n - 1) {
      return -1;
    }
    UnionFindImpl uf = new UnionFindImpl(n);
    for (int[] connection : connections) {
      uf.union(connection[0], connection[1]);
    }
    return uf.componentCount() - 1;
  }

  public int swimInWater(int[][] grid) {
    int n = grid.length;
    int total = n * n;
    int[][] cells = new int[total][3];
    int index = 0;
    for (int r = 0; r < n; r++) {
      for (int c = 0; c < n; c++) {
        cells[index++] = new int[] {grid[r][c], r, c};
      }
    }
    Arrays.sort(cells, java.util.Comparator.comparingInt(a -> a[0]));
    UnionFindImpl uf = new UnionFindImpl(total);
    boolean[][] active = new boolean[n][n];
    int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    for (int[] cell : cells) {
      int time = cell[0];
      int r = cell[1];
      int c = cell[2];
      active[r][c] = true;
      int id = r * n + c;
      for (int[] direction : directions) {
        int nr = r + direction[0];
        int nc = c + direction[1];
        if (nr >= 0 && nc >= 0 && nr < n && nc < n && active[nr][nc]) {
          uf.union(id, nr * n + nc);
        }
      }
      if (uf.connected(0, total - 1)) {
        return time;
      }
    }
    return -1;
  }

  public int numSimilarGroups(String[] strs) {
    int n = strs.length;
    UnionFindImpl uf = new UnionFindImpl(n);
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (similar(strs[i], strs[j])) {
          uf.union(i, j);
        }
      }
    }
    return uf.componentCount();
  }

  private boolean similar(String a, String b) {
    int diff = 0;
    for (int i = 0; i < a.length(); i++) {
      if (a.charAt(i) != b.charAt(i) && ++diff > 2) {
        return false;
      }
    }
    return diff == 0 || diff == 2;
  }
}
