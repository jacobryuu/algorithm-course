package algo.bst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class BSTOperationsTest {
  private final BSTOperations operations = new BSTOperations();

  @Test
  void insertDeleteAndValidationWorkForTypicalBst() {
    TreeNode root = null;
    for (int value : new int[] {5, 3, 6, 2, 4, 7}) {
      root = operations.insert(root, value);
    }

    assertTrue(operations.isValidBST(root));
    assertEquals(4, operations.kthSmallestInBST(root, 3));

    root = operations.delete(root, 3);

    assertTrue(operations.isValidBST(root));
    assertEquals(4, root.left.val);
  }

  @Test
  void deleteHandlesNodeWithTwoChildrenAndLeafDeletion() {
    TreeNode root =
        new TreeNode(
            8,
            new TreeNode(3, new TreeNode(1), new TreeNode(6, new TreeNode(4), new TreeNode(7))),
            new TreeNode(10, null, new TreeNode(14, new TreeNode(13), null)));

    root = operations.delete(root, 3);
    root = operations.delete(root, 13);

    assertTrue(operations.isValidBST(root));
    assertEquals(4, root.left.val);
    assertFalse(contains(root, 13));
  }

  @Test
  void invalidTreeIsDetectedAndKthSmallestRejectsTooLargeK() {
    TreeNode invalid =
        new TreeNode(5, new TreeNode(1), new TreeNode(4, new TreeNode(3), new TreeNode(6)));

    assertFalse(operations.isValidBST(invalid));
    assertThrows(
        NoSuchElementException.class, () -> operations.kthSmallestInBST(new TreeNode(1), 2));
  }

  @Test
  void lowestCommonAncestorUsesBstStructure() {
    TreeNode root =
        new TreeNode(
            6,
            new TreeNode(2, new TreeNode(0), new TreeNode(4, new TreeNode(3), new TreeNode(5))),
            new TreeNode(8, new TreeNode(7), new TreeNode(9)));

    TreeNode lca = operations.lowestCommonAncestorBST(root, root.left, root.left.right);

    assertEquals(2, lca.val);
  }

  private static boolean contains(TreeNode node, int target) {
    if (node == null) {
      return false;
    }
    if (node.val == target) {
      return true;
    }
    return contains(node.left, target) || contains(node.right, target);
  }
}
