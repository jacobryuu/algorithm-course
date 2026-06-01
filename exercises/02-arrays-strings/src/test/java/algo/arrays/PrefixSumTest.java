package algo.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PrefixSumTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    PrefixSum template = new PrefixSum();

    assertThrows(
        UnsupportedOperationException.class, () -> template.buildPrefixSum(new int[] {1, 2, 3}));
    assertThrows(
        UnsupportedOperationException.class, () -> template.rangeSum(new long[] {0, 1}, 0, 0));
    assertThrows(
        UnsupportedOperationException.class, () -> template.subarraySum(new int[] {1, 1, 1}, 2));
    assertThrows(
        UnsupportedOperationException.class, () -> template.buildPrefixSum2D(new int[][] {{1}}));
    assertThrows(
        UnsupportedOperationException.class,
        () -> template.regionSum(new long[][] {{0}}, 0, 0, 0, 0));
  }

  @Test
  void buildPrefixSumAndRangeSumWorkTogether() {
    PrefixSum solution = new PrefixSum.Solution();
    long[] prefix = solution.buildPrefixSum(new int[] {2, 4, 6, 8});

    assertArrayEquals(new long[] {0, 2, 6, 12, 20}, prefix);
    assertEquals(18L, solution.rangeSum(prefix, 1, 3));
  }

  @Test
  void subarraySumCountsTargetSums() {
    PrefixSum solution = new PrefixSum.Solution();

    assertEquals(2, solution.subarraySum(new int[] {1, 1, 1}, 2));
    assertEquals(3, solution.subarraySum(new int[] {1, -1, 0}, 0));
  }

  @Test
  void subarraySumHandlesIntOverflow() {
    // Prefix sums exceed Integer.MAX_VALUE; int arithmetic would silently overflow.
    PrefixSum solution = new PrefixSum.Solution();
    int big = Integer.MAX_VALUE;
    // [MAX, 1, -MAX]: subarrays summing to 1 are [MAX,1,-MAX] and [1] → 2
    assertEquals(2, solution.subarraySum(new int[] {big, 1, -big}, 1));
    // [MAX, -MAX]: prefix sums 0 → MAX → 0; subarray summing to 0 is [MAX,-MAX] and empty → 1
    // non-empty
    assertEquals(1, solution.subarraySum(new int[] {big, -big}, 0));
  }

  @Test
  void buildPrefixSum2DAndRegionSumSupportRectangles() {
    PrefixSum solution = new PrefixSum.Solution();
    int[][] matrix = {
      {3, 0, 1, 4, 2},
      {5, 6, 3, 2, 1},
      {1, 2, 0, 1, 5},
      {4, 1, 0, 1, 7},
      {1, 0, 3, 0, 5}
    };

    long[][] prefix = solution.buildPrefixSum2D(matrix);

    assertEquals(8L, solution.regionSum(prefix, 2, 1, 4, 3));
    assertEquals(11L, solution.regionSum(prefix, 1, 1, 2, 2));
  }

  @Test
  void buildPrefixSum2DHandlesEmptyMatrix() {
    PrefixSum solution = new PrefixSum.Solution();

    assertArrayEquals(new long[][] {{0L}}, solution.buildPrefixSum2D(new int[0][0]));
  }
}
