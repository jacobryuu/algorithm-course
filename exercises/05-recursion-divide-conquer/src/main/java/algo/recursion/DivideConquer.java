package algo.recursion;

import java.util.Arrays;
import java.util.Objects;

/** Divide-and-conquer algorithms for sorting, selection, and matrix multiplication. */
public final class DivideConquer {

  private DivideConquer() {}

  /**
   * Returns a sorted copy of the input array using merge sort.
   *
   * @param values values to sort
   * @return sorted copy of {@code values}
   */
  public static int[] mergeSort(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    int[] copy = Arrays.copyOf(values, values.length);
    int[] buffer = new int[copy.length];
    mergeSort(copy, buffer, 0, copy.length - 1);
    return copy;
  }

  /**
   * Counts inversions in the array, where an inversion is a pair {@code (i, j)} such that {@code i
   * < j} and {@code values[i] > values[j]}.
   *
   * @param values values to inspect
   * @return number of inversions
   */
  public static long countInversions(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    int[] copy = Arrays.copyOf(values, values.length);
    int[] buffer = new int[copy.length];
    return countInversions(copy, buffer, 0, copy.length - 1);
  }

  /**
   * Returns the {@code k}-th smallest element in the array using quick select. The order statistic
   * is zero-based, so {@code k = 0} returns the minimum value.
   *
   * @param values values to inspect
   * @param k zero-based order statistic
   * @return the {@code k}-th smallest element
   */
  public static int quickSelect(int[] values, int k) {
    Objects.requireNonNull(values, "values must not be null");
    if (values.length == 0) {
      throw new IllegalArgumentException("values must not be empty");
    }
    if (k < 0 || k >= values.length) {
      throw new IllegalArgumentException("k is out of range");
    }

    int[] copy = Arrays.copyOf(values, values.length);
    int left = 0;
    int right = copy.length - 1;
    while (left <= right) {
      int pivotIndex = partition(copy, left, right);
      if (pivotIndex == k) {
        return copy[pivotIndex];
      }
      if (pivotIndex < k) {
        left = pivotIndex + 1;
      } else {
        right = pivotIndex - 1;
      }
    }
    throw new IllegalStateException("Quick select failed to locate the requested element");
  }

  /**
   * Multiplies two matrices using the standard divide-and-accumulate recurrence.
   *
   * @param left left matrix
   * @param right right matrix
   * @return matrix product {@code left x right}
   */
  public static int[][] multiplyMatrix(int[][] left, int[][] right) {
    validateMatrix(left, "left");
    validateMatrix(right, "right");
    if (left[0].length != right.length) {
      throw new IllegalArgumentException("Matrix dimensions are incompatible for multiplication");
    }

    int[][] result = new int[left.length][right[0].length];
    multiply(left, right, result, 0, left.length, 0, left[0].length, 0, right[0].length);
    return result;
  }

  private static void mergeSort(int[] values, int[] buffer, int left, int right) {
    if (left >= right) {
      return;
    }
    int mid = left + (right - left) / 2;
    mergeSort(values, buffer, left, mid);
    mergeSort(values, buffer, mid + 1, right);
    merge(values, buffer, left, mid, right);
  }

  private static void merge(int[] values, int[] buffer, int left, int mid, int right) {
    int i = left;
    int j = mid + 1;
    int index = left;

    while (i <= mid && j <= right) {
      if (values[i] <= values[j]) {
        buffer[index++] = values[i++];
      } else {
        buffer[index++] = values[j++];
      }
    }
    while (i <= mid) {
      buffer[index++] = values[i++];
    }
    while (j <= right) {
      buffer[index++] = values[j++];
    }
    System.arraycopy(buffer, left, values, left, right - left + 1);
  }

  private static long countInversions(int[] values, int[] buffer, int left, int right) {
    if (left >= right) {
      return 0L;
    }
    int mid = left + (right - left) / 2;
    long inversions = countInversions(values, buffer, left, mid);
    inversions += countInversions(values, buffer, mid + 1, right);
    inversions += mergeAndCount(values, buffer, left, mid, right);
    return inversions;
  }

  private static long mergeAndCount(int[] values, int[] buffer, int left, int mid, int right) {
    int i = left;
    int j = mid + 1;
    int index = left;
    long inversions = 0L;

    while (i <= mid && j <= right) {
      if (values[i] <= values[j]) {
        buffer[index++] = values[i++];
      } else {
        buffer[index++] = values[j++];
        inversions += mid - i + 1L;
      }
    }
    while (i <= mid) {
      buffer[index++] = values[i++];
    }
    while (j <= right) {
      buffer[index++] = values[j++];
    }
    System.arraycopy(buffer, left, values, left, right - left + 1);
    return inversions;
  }

  private static int partition(int[] values, int left, int right) {
    int pivot = values[right];
    int storeIndex = left;
    for (int i = left; i < right; i++) {
      if (values[i] <= pivot) {
        swap(values, i, storeIndex++);
      }
    }
    swap(values, storeIndex, right);
    return storeIndex;
  }

  private static void swap(int[] values, int first, int second) {
    int temp = values[first];
    values[first] = values[second];
    values[second] = temp;
  }

  private static void validateMatrix(int[][] matrix, String name) {
    Objects.requireNonNull(matrix, name + " matrix must not be null");
    if (matrix.length == 0 || matrix[0].length == 0) {
      throw new IllegalArgumentException(name + " matrix must not be empty");
    }
    int columns = matrix[0].length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, name + " matrix rows must not be null");
      if (row.length != columns) {
        throw new IllegalArgumentException(name + " matrix must be rectangular");
      }
    }
  }

  private static void multiply(
      int[][] left,
      int[][] right,
      int[][] result,
      int rowStart,
      int rowEnd,
      int commonStart,
      int commonEnd,
      int colStart,
      int colEnd) {
    if (rowStart >= rowEnd || commonStart >= commonEnd || colStart >= colEnd) {
      return;
    }
    if (rowEnd - rowStart == 1 && commonEnd - commonStart == 1) {
      int multiplier = left[rowStart][commonStart];
      for (int column = colStart; column < colEnd; column++) {
        result[rowStart][column] += multiplier * right[commonStart][column];
      }
      return;
    }
    if (rowEnd - rowStart >= commonEnd - commonStart && rowEnd - rowStart >= colEnd - colStart) {
      int mid = rowStart + (rowEnd - rowStart) / 2;
      multiply(left, right, result, rowStart, mid, commonStart, commonEnd, colStart, colEnd);
      multiply(left, right, result, mid, rowEnd, commonStart, commonEnd, colStart, colEnd);
    } else if (commonEnd - commonStart >= colEnd - colStart) {
      int mid = commonStart + (commonEnd - commonStart) / 2;
      multiply(left, right, result, rowStart, rowEnd, commonStart, mid, colStart, colEnd);
      multiply(left, right, result, rowStart, rowEnd, mid, commonEnd, colStart, colEnd);
    } else {
      int mid = colStart + (colEnd - colStart) / 2;
      multiply(left, right, result, rowStart, rowEnd, commonStart, commonEnd, colStart, mid);
      multiply(left, right, result, rowStart, rowEnd, commonStart, commonEnd, mid, colEnd);
    }
  }

  /** Template API for divide-and-conquer exercises. */
  public static final class Template {
    public int[] mergeSort(int[] arr) {
      throw new UnsupportedOperationException("実装してください");
    }

    public long countInversions(int[] arr) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int quickSelect(int[] arr, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[][] multiplyMatrix(int[][] a, int[][] b) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
