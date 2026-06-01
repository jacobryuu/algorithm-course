package algo.bst;

/** Self-balancing AVL tree implementation. */
public class AVLTree {
  private AVLNode root;

  /** AVL node storing value, children, and cached height. */
  public static class AVLNode {
    public int value;
    public AVLNode left;
    public AVLNode right;
    public int height;

    AVLNode(int value) {
      this.value = value;
      this.height = 1;
    }
  }

  /**
   * Inserts a value into the AVL tree.
   *
   * @param value value to insert
   */
  public void insert(int value) {
    root = insert(root, value);
  }

  /**
   * Inserts a key into the provided subtree root and returns the rebalanced root.
   *
   * @param root subtree root
   * @param key key to insert
   * @return new subtree root
   */
  public AVLNode insert(AVLNode root, int key) {
    return insertNode(root, key);
  }

  /**
   * Deletes a value from the AVL tree when present.
   *
   * @param value value to delete
   */
  public void delete(int value) {
    root = delete(root, value);
  }

  /**
   * Deletes a key from the provided subtree root and returns the rebalanced root.
   *
   * @param root subtree root
   * @param key key to delete
   * @return new subtree root
   */
  public AVLNode delete(AVLNode root, int key) {
    return deleteNode(root, key);
  }

  /**
   * Returns the tree height.
   *
   * @return root height, or 0 for an empty tree
   */
  public int height() {
    return nodeHeight(root);
  }

  /**
   * Returns the height of a specific node.
   *
   * @param node node to inspect
   * @return node height, or 0 when {@code null}
   */
  public int height(AVLNode node) {
    return node == null ? 0 : node.height;
  }

  /**
   * Returns whether the tree contains the given value.
   *
   * @param value value to search for
   * @return {@code true} when found
   */
  public boolean contains(int value) {
    AVLNode current = root;
    while (current != null) {
      if (value < current.value) {
        current = current.left;
      } else if (value > current.value) {
        current = current.right;
      } else {
        return true;
      }
    }
    return false;
  }

  /**
   * Returns the current root node.
   *
   * @return root node, or {@code null} when empty
   */
  public AVLNode getRoot() {
    return root;
  }

  private AVLNode insertNode(AVLNode node, int value) {
    if (node == null) {
      return new AVLNode(value);
    }
    if (value < node.value) {
      node.left = insertNode(node.left, value);
    } else if (value > node.value) {
      node.right = insertNode(node.right, value);
    } else {
      return node;
    }
    updateHeight(node);
    return rebalance(node);
  }

  private AVLNode deleteNode(AVLNode node, int value) {
    if (node == null) {
      return null;
    }
    if (value < node.value) {
      node.left = deleteNode(node.left, value);
    } else if (value > node.value) {
      node.right = deleteNode(node.right, value);
    } else {
      if (node.left == null || node.right == null) {
        node = (node.left != null) ? node.left : node.right;
      } else {
        AVLNode successor = min(node.right);
        node.value = successor.value;
        node.right = deleteNode(node.right, successor.value);
      }
    }

    if (node == null) {
      return null;
    }
    updateHeight(node);
    return rebalance(node);
  }

  private AVLNode min(AVLNode node) {
    AVLNode current = node;
    while (current.left != null) {
      current = current.left;
    }
    return current;
  }

  private AVLNode rebalance(AVLNode node) {
    int balance = balance(node);
    if (balance > 1) {
      if (balance(node.left) < 0) {
        node.left = rotateLeft(node.left);
      }
      return rotateRight(node);
    }
    if (balance < -1) {
      if (balance(node.right) > 0) {
        node.right = rotateRight(node.right);
      }
      return rotateLeft(node);
    }
    return node;
  }

  private AVLNode rotateRight(AVLNode node) {
    AVLNode newRoot = node.left;
    AVLNode transferred = newRoot.right;

    newRoot.right = node;
    node.left = transferred;

    updateHeight(node);
    updateHeight(newRoot);
    return newRoot;
  }

  private AVLNode rotateLeft(AVLNode node) {
    AVLNode newRoot = node.right;
    AVLNode transferred = newRoot.left;

    newRoot.left = node;
    node.right = transferred;

    updateHeight(node);
    updateHeight(newRoot);
    return newRoot;
  }

  private int balance(AVLNode node) {
    return node == null ? 0 : nodeHeight(node.left) - nodeHeight(node.right);
  }

  private int nodeHeight(AVLNode node) {
    return node == null ? 0 : node.height;
  }

  private void updateHeight(AVLNode node) {
    node.height = Math.max(nodeHeight(node.left), nodeHeight(node.right)) + 1;
  }

  /** Template API for the AVL exercises. */
  public static class Template {
    public AVLNode insert(AVLNode root, int key) {
      throw new UnsupportedOperationException("実装してください");
    }

    public AVLNode delete(AVLNode root, int key) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int height(AVLNode node) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
