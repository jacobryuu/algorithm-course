package algo.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Prefix-sum exercises / 累積和の演習です。
 *
 * <p>Examples / 例:
 *
 * <pre>
 * buildPrefixSum([2,4,6]) = [0,2,6,12]
 * rangeSum(prefix, 1, 2) = 10
 * subarraySum([1,1,1], 2) = 2
 * </pre>
 */
public class PrefixSum {

  /** Builds a 1D prefix sum with one extra leading zero. / 先頭に 0 を持つ 1 次元累積和を作ります。 */
  public long[] buildPrefixSum(int[] numbers) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the inclusive range sum {@code [left, right]}. / 区間 {@code [left, right]} の総和を返します。 */
  public long rangeSum(long[] prefix, int left, int right) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Counts subarrays whose sum equals {@code target}. / 和が {@code target} の部分配列数を返します。 */
  public int subarraySum(int[] numbers, int target) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Builds a 2D prefix sum with an extra top row and left column of zeros. */
  public long[][] buildPrefixSum2D(int[][] matrix) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the inclusive sum of rectangle {@code (row1,col1) ... (row2,col2)}. */
  public long regionSum(long[][] prefix, int row1, int col1, int row2, int col2) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static class Solution extends PrefixSum {
    @Override
    public long[] buildPrefixSum(int[] numbers) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      long[] prefix = new long[numbers.length + 1];
      for (int i = 0; i < numbers.length; i++) {
        prefix[i + 1] = prefix[i] + numbers[i];
      }
      return prefix;
    }

    @Override
    public long rangeSum(long[] prefix, int left, int right) {
      Objects.requireNonNull(prefix, "prefix must not be null");
      int length = prefix.length - 1;
      if (left < 0 || right < left || right >= length) {
        throw new IllegalArgumentException("invalid range");
      }
      return prefix[right + 1] - prefix[left];
    }

    @Override
    public int subarraySum(int[] numbers, int target) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      // Use long keys to avoid silent int overflow corrupting the frequency map.
      Map<Long, Integer> counts = new HashMap<>();
      counts.put(0L, 1);
      long prefix = 0;
      int answer = 0;
      for (int value : numbers) {
        prefix += value;
        answer += counts.getOrDefault(prefix - target, 0);
        counts.put(prefix, counts.getOrDefault(prefix, 0) + 1);
      }
      return answer;
    }

    @Override
    public long[][] buildPrefixSum2D(int[][] matrix) {
      Objects.requireNonNull(matrix, "matrix must not be null");
      int rows = matrix.length;
      int cols = rows == 0 ? 0 : matrix[0].length;
      for (int[] row : matrix) {
        if (row == null || row.length != cols) {
          throw new IllegalArgumentException("matrix must be rectangular");
        }
      }
      long[][] prefix = new long[rows + 1][cols + 1];
      for (int r = 1; r <= rows; r++) {
        for (int c = 1; c <= cols; c++) {
          prefix[r][c] =
              matrix[r - 1][c - 1] + prefix[r - 1][c] + prefix[r][c - 1] - prefix[r - 1][c - 1];
        }
      }
      return prefix;
    }

    @Override
    public long regionSum(long[][] prefix, int row1, int col1, int row2, int col2) {
      Objects.requireNonNull(prefix, "prefix must not be null");
      int rows = prefix.length - 1;
      int cols = prefix[0].length - 1;
      if (row1 < 0 || col1 < 0 || row2 < row1 || col2 < col1 || row2 >= rows || col2 >= cols) {
        throw new IllegalArgumentException("invalid region");
      }
      return prefix[row2 + 1][col2 + 1]
          - prefix[row1][col2 + 1]
          - prefix[row2 + 1][col1]
          + prefix[row1][col1];
    }
  }
}
