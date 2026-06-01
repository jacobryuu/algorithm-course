package algo.intervaldp;

/** Tree dynamic-programming exercises on binary trees. */
public class TreeDP {
  private int maxPath;
  private int diameter;
  private int zigzag;

  /** Simple binary tree node used locally by this module. */
  public static class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
      this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  /**
   * Computes the maximum path sum in a binary tree.
   *
   * <p>A path may start and end at any nodes, but it must follow parent-child pointers.
   *
   * @param root tree root
   * @return maximum path sum
   */
  public int maxPathSum(TreeNode root) {
    maxPath = Integer.MIN_VALUE;
    maxGain(root);
    return maxPath;
  }

  private int maxGain(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int left = Math.max(0, maxGain(node.left));
    int right = Math.max(0, maxGain(node.right));
    maxPath = Math.max(maxPath, node.val + left + right);
    return node.val + Math.max(left, right);
  }

  /**
   * Solves House Robber III on a binary tree.
   *
   * @param root tree root
   * @return maximum amount that can be robbed without robbing adjacent nodes
   */
  public int robHouses3(TreeNode root) {
    int[] result = rob(root);
    return Math.max(result[0], result[1]);
  }

  private int[] rob(TreeNode node) {
    if (node == null) {
      return new int[] {0, 0};
    }
    int[] left = rob(node.left);
    int[] right = rob(node.right);
    int take = node.val + left[1] + right[1];
    int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
    return new int[] {take, skip};
  }

  /**
   * Computes the diameter of a binary tree measured in edges.
   *
   * @param root tree root
   * @return diameter in edges
   */
  public int diameterOfBinaryTree(TreeNode root) {
    diameter = 0;
    height(root);
    return diameter;
  }

  private int height(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int left = height(node.left);
    int right = height(node.right);
    diameter = Math.max(diameter, left + right);
    return 1 + Math.max(left, right);
  }

  /**
   * Finds the length of the longest zigzag path in edges.
   *
   * <p>A zigzag path alternates between taking a left edge and a right edge.
   *
   * @param root tree root
   * @return longest zigzag length in edges
   */
  public int longestZigzagPath(TreeNode root) {
    zigzag = 0;
    zigzag(root, true, 0);
    zigzag(root, false, 0);
    return zigzag;
  }

  private void zigzag(TreeNode node, boolean goLeft, int length) {
    if (node == null) {
      return;
    }
    zigzag = Math.max(zigzag, length);
    if (goLeft) {
      zigzag(node.left, false, length + 1);
      zigzag(node.right, true, 1);
    } else {
      zigzag(node.right, true, length + 1);
      zigzag(node.left, false, 1);
    }
  }
}
