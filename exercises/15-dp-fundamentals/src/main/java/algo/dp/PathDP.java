package algo.dp;

import java.util.ArrayDeque;
import java.util.Deque;

/** Grid and path-based dynamic programming exercises. */
public class PathDP {

  /**
   * Computes the minimum path sum from the top-left to the bottom-right corner moving only right or
   * down.
   *
   * @param grid non-negative grid costs
   * @return minimum achievable path sum
   */
  public int minPathSum(int[][] grid) {
    int rows = grid.length;
    int cols = grid[0].length;
    int[][] dp = new int[rows][cols];
    dp[0][0] = grid[0][0];
    for (int r = 1; r < rows; r++) {
      dp[r][0] = dp[r - 1][0] + grid[r][0];
    }
    for (int c = 1; c < cols; c++) {
      dp[0][c] = dp[0][c - 1] + grid[0][c];
    }
    for (int r = 1; r < rows; r++) {
      for (int c = 1; c < cols; c++) {
        dp[r][c] = Math.min(dp[r - 1][c], dp[r][c - 1]) + grid[r][c];
      }
    }
    return dp[rows - 1][cols - 1];
  }

  /**
   * Counts monotone paths from the top-left to the bottom-right corner of an {@code m x n} grid.
   *
   * @param m number of rows
   * @param n number of columns
   * @return number of unique paths
   */
  public int uniquePaths(int m, int n) {
    int[] dp = new int[n];
    for (int c = 0; c < n; c++) {
      dp[c] = 1;
    }
    for (int r = 1; r < m; r++) {
      for (int c = 1; c < n; c++) {
        dp[c] += dp[c - 1];
      }
    }
    return dp[n - 1];
  }

  /**
   * Finds the area of the largest square consisting only of {@code '1'} cells.
   *
   * @param matrix binary matrix
   * @return maximal square area
   */
  public int maximalSquare(char[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    int[][] dp = new int[rows + 1][cols + 1];
    int best = 0;
    for (int r = 1; r <= rows; r++) {
      for (int c = 1; c <= cols; c++) {
        if (matrix[r - 1][c - 1] == '1') {
          dp[r][c] = 1 + Math.min(dp[r - 1][c - 1], Math.min(dp[r - 1][c], dp[r][c - 1]));
          best = Math.max(best, dp[r][c]);
        }
      }
    }
    return best * best;
  }

  /**
   * Finds the area of the largest rectangle containing only {@code '1'} cells.
   *
   * <p>The solution converts each row into a histogram and solves each histogram in linear time.
   *
   * @param matrix binary matrix
   * @return maximal rectangle area
   */
  public int maximalRectangle(char[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    int[] heights = new int[cols];
    int best = 0;
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        heights[c] = matrix[r][c] == '1' ? heights[c] + 1 : 0;
      }
      best = Math.max(best, largestRectangleArea(heights));
    }
    return best;
  }

  private int largestRectangleArea(int[] heights) {
    Deque<Integer> stack = new ArrayDeque<>();
    int best = 0;
    for (int i = 0; i <= heights.length; i++) {
      int current = i == heights.length ? 0 : heights[i];
      while (!stack.isEmpty() && heights[stack.peek()] > current) {
        int h = heights[stack.pop()];
        int left = stack.isEmpty() ? -1 : stack.peek();
        best = Math.max(best, h * (i - left - 1));
      }
      stack.push(i);
    }
    return best;
  }
}
