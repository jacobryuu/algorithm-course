package algo.bst;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AVLTreeTest {
  @Test
  void insertionsMaintainAvlBalance() {
    AVLTree tree = new AVLTree();
    for (int value : new int[] {10, 20, 30, 40, 50, 25}) {
      tree.insert(value);
    }

    assertTrue(isBalanced(tree.getRoot()));
    assertTrue(tree.contains(25));
    assertTrue(tree.height() <= 3);
  }

  @Test
  void rootBasedApiMaintainsBalance() {
    AVLTree tree = new AVLTree();
    AVLTree.AVLNode root = null;
    for (int value : new int[] {30, 20, 40, 10, 25, 35, 50}) {
      root = tree.insert(root, value);
    }
    root = tree.delete(root, 20);

    assertTrue(isBalanced(root));
    assertTrue(tree.height(root) <= 3);
  }

  @Test
  void deletionsMaintainAvlBalance() {
    AVLTree tree = new AVLTree();
    for (int value : new int[] {9, 5, 10, 0, 6, 11, -1, 1, 2}) {
      tree.insert(value);
    }

    tree.delete(10);
    tree.delete(0);

    assertTrue(isBalanced(tree.getRoot()));
    assertFalse(tree.contains(10));
    assertFalse(tree.contains(0));
  }

  private static boolean isBalanced(AVLTree.AVLNode node) {
    return checkHeight(node) >= 0;
  }

  private static int checkHeight(AVLTree.AVLNode node) {
    if (node == null) {
      return 0;
    }
    int leftHeight = checkHeight(node.left);
    int rightHeight = checkHeight(node.right);
    if (leftHeight < 0 || rightHeight < 0 || Math.abs(leftHeight - rightHeight) > 1) {
      return -1;
    }
    return Math.max(leftHeight, rightHeight) + 1;
  }
}
