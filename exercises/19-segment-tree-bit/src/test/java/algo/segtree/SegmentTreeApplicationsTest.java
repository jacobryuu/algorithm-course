package algo.segtree;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SegmentTreeApplicationsTest {
  private final SegmentTreeApplications applications = new SegmentTreeApplications();

  @Test
  void solvesFallingSquares() {
    assertArrayEquals(
        new int[] {2, 5, 5}, applications.fallingSquares(new int[][] {{1, 2}, {2, 3}, {6, 1}}));
  }

  @Test
  void countsRangeSums() {
    assertEquals(3, applications.countRangeSum(new int[] {-2, 5, -1}, -2, 2));
  }

  @Test
  void countsReversePairs() {
    assertEquals(2, applications.reversePairs(new int[] {1, 3, 2, 3, 1}));
  }
}
