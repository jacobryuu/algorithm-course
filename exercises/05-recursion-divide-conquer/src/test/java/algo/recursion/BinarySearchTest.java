package algo.recursion;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BinarySearchTest {

  @Test
  void searchInsertFindsExistingIndexOrInsertionPoint() {
    int[] values = {1, 3, 5, 6};

    assertEquals(2, BinarySearch.searchInsert(values, 5));
    assertEquals(1, BinarySearch.searchInsert(values, 2));
    assertEquals(4, BinarySearch.searchInsert(values, 7));
    assertEquals(0, BinarySearch.searchInsert(values, 0));
  }

  @Test
  void searchRangeFindsFirstAndLastOccurrence() {
    int[] values = {5, 7, 7, 8, 8, 10};

    assertArrayEquals(new int[] {3, 4}, BinarySearch.searchRange(values, 8));
    assertArrayEquals(new int[] {-1, -1}, BinarySearch.searchRange(values, 6));
    assertArrayEquals(new int[] {0, 1}, BinarySearch.searchRange(new int[] {2, 2}, 2));
  }

  @Test
  void findMedianSortedArraysHandlesOddAndEvenCombinedLength() {
    assertEquals(2.0, BinarySearch.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}));
    assertEquals(2.5, BinarySearch.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}));
    assertEquals(1.0, BinarySearch.findMedianSortedArrays(new int[] {}, new int[] {1}));
  }

  @Test
  void findMedianSortedArraysRejectsTwoEmptyArrays() {
    assertThrows(
        IllegalArgumentException.class,
        () -> BinarySearch.findMedianSortedArrays(new int[] {}, new int[] {}));
  }

  @Test
  void searchRotatedArrayFindsTargetAcrossPivot() {
    int[] values = {4, 5, 6, 7, 0, 1, 2};

    assertEquals(4, BinarySearch.searchRotatedArray(values, 0));
    assertEquals(1, BinarySearch.searchRotatedArray(values, 5));
    assertEquals(-1, BinarySearch.searchRotatedArray(values, 3));
  }

  @Test
  void minInRotatedArrayFindsMinimumAndRejectsEmptyArray() {
    assertEquals(0, BinarySearch.minInRotatedArray(new int[] {4, 5, 6, 7, 0, 1, 2}));
    assertEquals(1, BinarySearch.minInRotatedArray(new int[] {1, 2, 3}));
    assertThrows(
        IllegalArgumentException.class, () -> BinarySearch.minInRotatedArray(new int[] {}));
  }
}
