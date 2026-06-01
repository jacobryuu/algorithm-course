package algo.bst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TreeMapApplicationsTest {
  private final TreeMapApplications applications = new TreeMapApplications();

  @Test
  void countSmallerNumbersCountsValuesToTheRight() {
    assertArrayEquals(
        new int[] {2, 1, 1, 0}, applications.countSmallerNumbers(new int[] {5, 2, 6, 1}));
    assertArrayEquals(new int[] {0, 0, 0}, applications.countSmallerNumbers(new int[] {2, 2, 2}));
  }

  @Test
  void slidingWindowMedianHandlesOddAndEvenWindows() {
    TreeMapApplications.SlidingWindowMedian median = new TreeMapApplications.SlidingWindowMedian();

    assertArrayEquals(
        new double[] {1.0, -1.0, -1.0, 3.0, 5.0, 6.0},
        median.medianSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3),
        1e-9);
    assertArrayEquals(
        new double[] {2.5, 3.0, 2.5}, median.medianSlidingWindow(new int[] {1, 4, 2, 3}, 2), 1e-9);
  }

  @Test
  void containsNearbyAlmostDuplicateRespectsIndexAndValueBounds() {
    assertTrue(applications.containsNearbyAlmostDuplicate(new int[] {1, 2, 3, 1}, 3, 0));
    assertTrue(applications.containsNearbyAlmostDuplicate(new int[] {1, 5, 9, 1}, 3, 3));
    assertFalse(applications.containsNearbyAlmostDuplicate(new int[] {1, 5, 9, 1, 5, 9}, 2, 3));
    assertFalse(applications.containsNearbyAlmostDuplicate(new int[] {1, 2}, 0, 1));
  }
}
