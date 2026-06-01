package algo.bst;

/** Binary tree node used by BST exercises. */
public class TreeNode {
  public int val;
  public TreeNode left;
  public TreeNode right;

  /**
   * Creates a node with the supplied value.
   *
   * @param val node value
   */
  public TreeNode(int val) {
    this.val = val;
  }

  /**
   * Creates a node with value and child references.
   *
   * @param val node value
   * @param left left child
   * @param right right child
   */
  public TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}
