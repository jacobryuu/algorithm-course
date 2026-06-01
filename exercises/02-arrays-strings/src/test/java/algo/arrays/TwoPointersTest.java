package algo.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TwoPointersTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    TwoPointers template = new TwoPointers();

    assertThrows(
        UnsupportedOperationException.class, () -> template.twoSumSorted(new int[] {2, 7}, 9));
    assertThrows(UnsupportedOperationException.class, () -> template.maxArea(new int[] {1, 1}));
    assertThrows(
        UnsupportedOperationException.class, () -> template.threeSum(new int[] {-1, 0, 1}));
    assertThrows(UnsupportedOperationException.class, () -> template.reverseWords("hello world"));
  }

  @Test
  void twoSumSortedFindsPairOrReportsMissingPair() {
    TwoPointers solution = new TwoPointers.Solution();

    assertArrayEquals(new int[] {0, 1}, solution.twoSumSorted(new int[] {2, 7, 11, 15}, 9));
    assertArrayEquals(new int[] {-1, -1}, solution.twoSumSorted(new int[] {1, 2, 4, 8}, 15));
  }

  @Test
  void maxAreaFindsBestContainer() {
    TwoPointers solution = new TwoPointers.Solution();

    assertEquals(49, solution.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
    assertEquals(1, solution.maxArea(new int[] {1, 1}));
  }

  @Test
  void threeSumReturnsUniqueTriplets() {
    TwoPointers solution = new TwoPointers.Solution();

    assertArrayEquals(
        new int[][] {{-1, -1, 2}, {-1, 0, 1}}, solution.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
    assertArrayEquals(new int[0][], solution.threeSum(new int[] {1, 2, 3}));
  }

  @Test
  void reverseWordsTrimsAndReversesWordOrder() {
    TwoPointers solution = new TwoPointers.Solution();

    assertEquals("world hello", solution.reverseWords("  hello   world  "));
    assertEquals("", solution.reverseWords("   "));
  }
}
