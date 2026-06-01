package algo.dpopt;

/** DP optimizations implemented with a Li Chao tree. */
public class ConvexHullTrick {

  /**
   * Computes a minimum-cost jumping DP.
   *
   * <p>Let {@code jumps[i]} be the position of platform {@code i}. Starting on platform {@code 0}
   * at zero cost, moving from platform {@code j} to {@code i > j} costs {@code dp[j] + costs[j] *
   * (jumps[i] - jumps[j])}. The method returns {@code dp[n-1]}.
   *
   * @param jumps non-decreasing platform positions
   * @param costs linear jump multipliers
   * @return minimum cost to reach the last platform
   */
  public long minCostJumping(int[] jumps, int[] costs) {
    int n = jumps.length;
    long minX = jumps[0];
    long maxX = jumps[0];
    for (int x : jumps) {
      minX = Math.min(minX, x);
      maxX = Math.max(maxX, x);
    }
    LiChaoTree tree = new LiChaoTree(minX, maxX);
    long[] dp = new long[n];
    tree.addLine(costs[0], -1L * costs[0] * jumps[0]);
    for (int i = 1; i < n; i++) {
      dp[i] = tree.query(jumps[i]);
      tree.addLine(costs[i], dp[i] - 1L * costs[i] * jumps[i]);
    }
    return dp[n - 1];
  }

  /**
   * Solves the quadratic-prefix DP {@code dp[i] = min_j(dp[j] + (prefix[i] - prefix[j])^2)}.
   *
   * <p>The answer returned is {@code dp[n]} where {@code prefix[i]} is the prefix sum of the first
   * {@code i} elements.
   *
   * @param arr input array
   * @return optimal DP value
   */
  public long slopeOptimizationDP(int[] arr) {
    long[] prefix = new long[arr.length + 1];
    long minX = 0;
    long maxX = 0;
    for (int i = 0; i < arr.length; i++) {
      prefix[i + 1] = prefix[i] + arr[i];
      minX = Math.min(minX, prefix[i + 1]);
      maxX = Math.max(maxX, prefix[i + 1]);
    }
    LiChaoTree tree = new LiChaoTree(minX, maxX);
    long[] dp = new long[arr.length + 1];
    tree.addLine(0, 0);
    for (int i = 1; i <= arr.length; i++) {
      long x = prefix[i];
      dp[i] = x * x + tree.query(x);
      tree.addLine(-2L * x, dp[i] + x * x);
    }
    return dp[arr.length];
  }

  private static final class LiChaoTree {
    private final long leftBound;
    private final long rightBound;
    private Node root;

    private LiChaoTree(long leftBound, long rightBound) {
      this.leftBound = leftBound;
      this.rightBound = rightBound;
    }

    private void addLine(long slope, long intercept) {
      root = insert(root, leftBound, rightBound, new Line(slope, intercept));
    }

    private Node insert(Node node, long left, long right, Line line) {
      if (node == null) {
        return new Node(line);
      }
      long mid = left + (right - left) / 2;
      boolean leftBetter = line.valueAt(left) < node.line.valueAt(left);
      boolean midBetter = line.valueAt(mid) < node.line.valueAt(mid);
      if (midBetter) {
        Line temp = node.line;
        node.line = line;
        line = temp;
      }
      if (left == right) {
        return node;
      }
      if (leftBetter != midBetter) {
        node.left = insert(node.left, left, mid, line);
      } else {
        node.right = insert(node.right, mid + 1, right, line);
      }
      return node;
    }

    private long query(long x) {
      return query(root, leftBound, rightBound, x);
    }

    private long query(Node node, long left, long right, long x) {
      if (node == null) {
        return Long.MAX_VALUE / 4;
      }
      long answer = node.line.valueAt(x);
      if (left == right) {
        return answer;
      }
      long mid = left + (right - left) / 2;
      if (x <= mid) {
        return Math.min(answer, query(node.left, left, mid, x));
      }
      return Math.min(answer, query(node.right, mid + 1, right, x));
    }

    private static final class Node {
      private Line line;
      private Node left;
      private Node right;

      private Node(Line line) {
        this.line = line;
      }
    }

    private record Line(long slope, long intercept) {
      private long valueAt(long x) {
        return slope * x + intercept;
      }
    }
  }
}
