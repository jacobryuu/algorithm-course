package algo.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/** Template and reference solutions for monotonic deque problems. */
public class MonotonicDeque {

  /**
   * Computes the maximum value for each sliding window.
   *
   * @param nums input values
   * @param k window size
   * @return window maxima
   */
  public int[] slidingWindowMax(int[] nums, int k) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Finds the shortest subarray with sum at least {@code k}.
   *
   * @param nums input values
   * @param k target sum
   * @return shortest length, or {@code -1} when not found
   */
  public int shortestSubarrayWithSumAtLeastK(int[] nums, int k) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working implementation of monotonic deque exercises. */
  public static class Solution extends MonotonicDeque {
    @Override
    public int[] slidingWindowMax(int[] nums, int k) {
      if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
        return new int[0];
      }

      int[] result = new int[nums.length - k + 1];
      Deque<Integer> deque = new ArrayDeque<>();
      for (int i = 0; i < nums.length; i++) {
        while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
          deque.pollFirst();
        }
        while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
          deque.pollLast();
        }
        deque.offerLast(i);
        if (i >= k - 1) {
          result[i - k + 1] = nums[deque.peekFirst()];
        }
      }
      return result;
    }

    @Override
    public int shortestSubarrayWithSumAtLeastK(int[] nums, int k) {
      if (nums == null || nums.length == 0) {
        return -1;
      }

      long[] prefix = new long[nums.length + 1];
      for (int i = 0; i < nums.length; i++) {
        prefix[i + 1] = prefix[i] + nums[i];
      }

      int best = Integer.MAX_VALUE;
      Deque<Integer> deque = new ArrayDeque<>();
      for (int i = 0; i < prefix.length; i++) {
        while (!deque.isEmpty() && prefix[i] - prefix[deque.peekFirst()] >= k) {
          best = Math.min(best, i - deque.pollFirst());
        }
        while (!deque.isEmpty() && prefix[i] <= prefix[deque.peekLast()]) {
          deque.pollLast();
        }
        deque.offerLast(i);
      }
      return best == Integer.MAX_VALUE ? -1 : best;
    }
  }
}
