package algo.complexity;

import java.util.Objects;

/**
 * Master theorem related exercises / Master Theorem 関連の演習です。
 *
 * <p>Problems / 問題:
 *
 * <ul>
 *   <li>{@code mergesortCount}: sort an array and count element-to-element comparisons.
 *   <li>{@code strassenMultiply}: return the number of scalar multiplications used by Strassen's
 *       algorithm for square matrices whose size is a power of two.
 * </ul>
 *
 * <p>Examples / 例:
 *
 * <pre>
 * mergesortCount([3,1,2,4]) = 5
 * strassenMultiply(2x2, 2x2) = 7
 * </pre>
 */
public class MasterTheoremExercise {

  /**
   * Sorts the given array in ascending order and returns the number of comparisons.
   * 配列を昇順に整列し、その過程での比較回数を返します。
   */
  public long mergesortCount(int[] values) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Returns the scalar multiplication count of Strassen multiplication for two square power-of-two
   * matrices. 2 の冪サイズ正方行列に対する Strassen 法の乗算回数を返します。
   */
  public long strassenMultiply(int[][] left, int[][] right) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static class Solution extends MasterTheoremExercise {
    @Override
    public long mergesortCount(int[] values) {
      Objects.requireNonNull(values, "values must not be null");
      if (values.length < 2) {
        return 0L;
      }
      int[] buffer = new int[values.length];
      return mergeSort(values, buffer, 0, values.length - 1);
    }

    @Override
    public long strassenMultiply(int[][] left, int[][] right) {
      int n = validateSquarePowerOfTwo(left, right);
      return countStrassenMultiplications(n);
    }

    private long mergeSort(int[] values, int[] buffer, int left, int right) {
      if (left >= right) {
        return 0L;
      }
      int mid = left + (right - left) / 2;
      long comparisons = mergeSort(values, buffer, left, mid);
      comparisons += mergeSort(values, buffer, mid + 1, right);
      comparisons += merge(values, buffer, left, mid, right);
      return comparisons;
    }

    private long merge(int[] values, int[] buffer, int left, int mid, int right) {
      int i = left;
      int j = mid + 1;
      int write = left;
      long comparisons = 0L;

      while (i <= mid && j <= right) {
        comparisons++;
        if (values[i] <= values[j]) {
          buffer[write++] = values[i++];
        } else {
          buffer[write++] = values[j++];
        }
      }
      while (i <= mid) {
        buffer[write++] = values[i++];
      }
      while (j <= right) {
        buffer[write++] = values[j++];
      }
      System.arraycopy(buffer, left, values, left, right - left + 1);
      return comparisons;
    }

    private int validateSquarePowerOfTwo(int[][] left, int[][] right) {
      Objects.requireNonNull(left, "left must not be null");
      Objects.requireNonNull(right, "right must not be null");
      if (left.length == 0 || right.length == 0 || left.length != right.length) {
        throw new IllegalArgumentException("matrices must be non-empty and share the same size");
      }
      int n = left.length;
      for (int[] row : left) {
        if (row == null || row.length != n) {
          throw new IllegalArgumentException("left matrix must be square");
        }
      }
      for (int[] row : right) {
        if (row == null || row.length != n) {
          throw new IllegalArgumentException("right matrix must be square");
        }
      }
      if ((n & (n - 1)) != 0) {
        throw new IllegalArgumentException("matrix size must be a power of two");
      }
      return n;
    }

    private long countStrassenMultiplications(int n) {
      if (n == 1) {
        return 1L;
      }
      return 7L * countStrassenMultiplications(n / 2);
    }
  }
}
