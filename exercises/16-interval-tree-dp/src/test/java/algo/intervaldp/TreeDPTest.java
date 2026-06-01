package algo.intervaldp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import algo.intervaldp.TreeDP.TreeNode;
import org.junit.jupiter.api.Test;

class TreeDPTest {

  private final TreeDP treeDP = new TreeDP();

  @Test
  void solvesMaximumPathAndRobberProblems() {
    TreeNode maxPathTree =
        new TreeNode(-10, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
    assertEquals(42, treeDP.maxPathSum(maxPathTree));

    TreeNode robberTree =
        new TreeNode(
            3, new TreeNode(2, null, new TreeNode(3)), new TreeNode(3, null, new TreeNode(1)));
    assertEquals(7, treeDP.robHouses3(robberTree));
  }

  @Test
  void computesDiameterAndLongestZigzag() {
    TreeNode diameterTree =
        new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5)), new TreeNode(3));
    assertEquals(3, treeDP.diameterOfBinaryTree(diameterTree));

    TreeNode zigzagTree =
        new TreeNode(
            1, null, new TreeNode(1, new TreeNode(1, null, new TreeNode(1)), new TreeNode(1)));
    assertEquals(3, treeDP.longestZigzagPath(zigzagTree));
  }
}
