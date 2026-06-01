package algo.bst;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/** Core binary search tree operations. */
public class BSTOperations {
  /**
   * Inserts {@code val} into the BST.
   *
   * @param root current root
   * @param val value to insert
   * @return root after insertion
   */
  public TreeNode insert(TreeNode root, int val) {
    if (root == null) {
      return new TreeNode(val);
    }
    if (val < root.val) {
      root.left = insert(root.left, val);
    } else if (val > root.val) {
      root.right = insert(root.right, val);
    }
    return root;
  }

  /**
   * Deletes {@code key} from the BST when present.
   *
   * @param root current root
   * @param key value to delete
   * @return root after deletion
   */
  public TreeNode delete(TreeNode root, int key) {
    if (root == null) {
      return null;
    }
    if (key < root.val) {
      root.left = delete(root.left, key);
    } else if (key > root.val) {
      root.right = delete(root.right, key);
    } else {
      if (root.left == null) {
        return root.right;
      }
      if (root.right == null) {
        return root.left;
      }
      TreeNode successor = min(root.right);
      root.val = successor.val;
      root.right = delete(root.right, successor.val);
    }
    return root;
  }

  /**
   * Returns whether the tree satisfies BST ordering rules.
   *
   * @param root tree root
   * @return {@code true} when valid
   */
  public boolean isValidBST(TreeNode root) {
    return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
  }

  /**
   * Returns the kth smallest element using one-based indexing.
   *
   * @param root tree root
   * @param k one-based rank
   * @return kth smallest value
   */
  public int kthSmallestInBST(TreeNode root, int k) {
    if (k <= 0) {
      throw new IllegalArgumentException("k must be positive");
    }
    Deque<TreeNode> stack = new ArrayDeque<>();
    TreeNode current = root;
    int visited = 0;

    while (current != null || !stack.isEmpty()) {
      while (current != null) {
        stack.push(current);
        current = current.left;
      }
      current = stack.pop();
      visited++;
      if (visited == k) {
        return current.val;
      }
      current = current.right;
    }
    throw new NoSuchElementException("k exceeds node count");
  }

  /**
   * Returns the lowest common ancestor of two nodes in a BST.
   *
   * @param root root of the BST
   * @param p first node
   * @param q second node
   * @return lowest common ancestor, or {@code null} when root is null
   */
  public TreeNode lowestCommonAncestorBST(TreeNode root, TreeNode p, TreeNode q) {
    TreeNode current = root;
    while (current != null) {
      if (p.val < current.val && q.val < current.val) {
        current = current.left;
      } else if (p.val > current.val && q.val > current.val) {
        current = current.right;
      } else {
        return current;
      }
    }
    return null;
  }

  private boolean validate(TreeNode node, long lower, long upper) {
    if (node == null) {
      return true;
    }
    if (node.val <= lower || node.val >= upper) {
      return false;
    }
    return validate(node.left, lower, node.val) && validate(node.right, node.val, upper);
  }

  private TreeNode min(TreeNode node) {
    TreeNode current = node;
    while (current.left != null) {
      current = current.left;
    }
    return current;
  }

  /** Template API for BST exercises. */
  public static class Template {
    public TreeNode insert(TreeNode root, int val) {
      throw new UnsupportedOperationException("実装してください");
    }

    public TreeNode delete(TreeNode root, int val) {
      throw new UnsupportedOperationException("実装してください");
    }

    public boolean isValidBST(TreeNode root) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int kthSmallestInBST(TreeNode root, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public TreeNode lowestCommonAncestorBST(TreeNode root, TreeNode p, TreeNode q) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
