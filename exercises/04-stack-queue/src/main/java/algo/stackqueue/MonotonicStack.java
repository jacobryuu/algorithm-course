package algo.stackqueue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/** Template and reference solutions for monotonic stack problems. */
public class MonotonicStack {

  /**
   * Computes the next greater value to the right for each element.
   *
   * @param nums input values
   * @return next greater values, or {@code -1} when none exists
   */
  public int[] nextGreaterElement(int[] nums) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Finds the largest rectangle that can be formed in a histogram.
   *
   * @param heights histogram heights
   * @return maximum rectangle area
   */
  public int largestRectangleInHistogram(int[] heights) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Computes the number of days until a warmer temperature for each day.
   *
   * @param temperatures daily temperatures
   * @return waiting days for each index
   */
  public int[] dailyTemperatures(int[] temperatures) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Computes trapped rain water at each index.
   *
   * @param heights elevation map
   * @return trapped water amount for each index
   */
  public int[] trapRainWater(int[] heights) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working implementation of monotonic stack exercises. */
  public static class Solution extends MonotonicStack {
    @Override
    public int[] nextGreaterElement(int[] nums) {
      if (nums == null || nums.length == 0) {
        return new int[0];
      }

      int[] result = new int[nums.length];
      Arrays.fill(result, -1);
      Deque<Integer> stack = new ArrayDeque<>();
      for (int i = 0; i < nums.length; i++) {
        while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
          result[stack.pop()] = nums[i];
        }
        stack.push(i);
      }
      return result;
    }

    @Override
    public int largestRectangleInHistogram(int[] heights) {
      if (heights == null || heights.length == 0) {
        return 0;
      }

      int maxArea = 0;
      Deque<Integer> stack = new ArrayDeque<>();
      for (int i = 0; i <= heights.length; i++) {
        int currentHeight = i == heights.length ? 0 : heights[i];
        while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
          int height = heights[stack.pop()];
          int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
          int width = i - leftBoundary - 1;
          maxArea = Math.max(maxArea, height * width);
        }
        stack.push(i);
      }
      return maxArea;
    }

    @Override
    public int[] dailyTemperatures(int[] temperatures) {
      if (temperatures == null || temperatures.length == 0) {
        return new int[0];
      }

      int[] answer = new int[temperatures.length];
      Deque<Integer> stack = new ArrayDeque<>();
      for (int i = 0; i < temperatures.length; i++) {
        while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
          int previousIndex = stack.pop();
          answer[previousIndex] = i - previousIndex;
        }
        stack.push(i);
      }
      return answer;
    }

    @Override
    public int[] trapRainWater(int[] heights) {
      if (heights == null || heights.length == 0) {
        return new int[0];
      }

      int[] leftMax = new int[heights.length];
      int[] rightMax = new int[heights.length];
      leftMax[0] = heights[0];
      for (int i = 1; i < heights.length; i++) {
        leftMax[i] = Math.max(leftMax[i - 1], heights[i]);
      }

      rightMax[heights.length - 1] = heights[heights.length - 1];
      for (int i = heights.length - 2; i >= 0; i--) {
        rightMax[i] = Math.max(rightMax[i + 1], heights[i]);
      }

      int[] trapped = new int[heights.length];
      for (int i = 0; i < heights.length; i++) {
        trapped[i] = Math.max(0, Math.min(leftMax[i], rightMax[i]) - heights[i]);
      }
      return trapped;
    }
  }
}
