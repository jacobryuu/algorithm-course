package algo.recursion;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DivideConquerTest {

  @Test
  void mergeSortReturnsSortedCopyWithoutMutatingInput() {
    int[] input = {5, 1, 4, 2, 8, 2};

    int[] sorted = DivideConquer.mergeSort(input);

    assertArrayEquals(new int[] {1, 2, 2, 4, 5, 8}, sorted);
    assertArrayEquals(new int[] {5, 1, 4, 2, 8, 2}, input);
  }

  @Test
  void mergeSortHandlesSingleElementAndEmptyArray() {
    assertArrayEquals(new int[] {7}, DivideConquer.mergeSort(new int[] {7}));
    assertArrayEquals(new int[0], DivideConquer.mergeSort(new int[0]));
  }

  @Test
  void countInversionsCountsClassicExampleAndSortedArray() {
    assertEquals(3L, DivideConquer.countInversions(new int[] {2, 4, 1, 3, 5}));
    assertEquals(0L, DivideConquer.countInversions(new int[] {1, 2, 3, 4}));
  }

  @Test
  void quickSelectFindsRequestedOrderStatistic() {
    int[] values = {7, 10, 4, 3, 20, 15};

    assertEquals(3, DivideConquer.quickSelect(values, 0));
    assertEquals(7, DivideConquer.quickSelect(values, 2));
    assertEquals(20, DivideConquer.quickSelect(values, 5));
  }

  @Test
  void quickSelectRejectsInvalidArguments() {
    assertThrows(IllegalArgumentException.class, () -> DivideConquer.quickSelect(new int[0], 0));
    assertThrows(
        IllegalArgumentException.class, () -> DivideConquer.quickSelect(new int[] {1, 2, 3}, -1));
    assertThrows(
        IllegalArgumentException.class, () -> DivideConquer.quickSelect(new int[] {1, 2, 3}, 3));
  }

  @Test
  void multiplyMatrixMultipliesCompatibleMatrices() {
    int[][] left = {
      {1, 2, 3},
      {4, 5, 6}
    };
    int[][] right = {
      {7, 8},
      {9, 10},
      {11, 12}
    };

    int[][] product = DivideConquer.multiplyMatrix(left, right);

    assertArrayEquals(
        new int[][] {
          {58, 64},
          {139, 154}
        },
        product);
  }

  @Test
  void multiplyMatrixRejectsInvalidMatrices() {
    assertThrows(
        IllegalArgumentException.class,
        () -> DivideConquer.multiplyMatrix(new int[][] {{1, 2}}, new int[][] {{1}, {2}, {3}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> DivideConquer.multiplyMatrix(new int[][] {{1, 2}, {3}}, new int[][] {{1}, {2}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> DivideConquer.multiplyMatrix(new int[][] {{1, 2}}, new int[][] {{}}));
  }
}
