package algo.dpopt;

import java.util.ArrayDeque;
import java.util.Deque;

/** Sliding-window and monotonic-queue DP exercises. */
public class MonotonicQueueDP {

  /**
   * Finds the maximum subarray sum whose length is at most {@code k}.
   *
   * <p>The method uses prefix sums and keeps the minimum prefix value in the last {@code k}
   * positions.
   *
   * @param nums input array
   * @param k maximum allowed subarray length
   * @return best achievable sum
   */
  public int maxSumSubarrayOfSizeAtMostK(int[] nums, int k) {
    long[] prefix = new long[nums.length + 1];
    for (int i = 0; i < nums.length; i++) {
      prefix[i + 1] = prefix[i] + nums[i];
    }
    Deque<Integer> deque = new ArrayDeque<>();
    deque.offer(0);
    long best = Long.MIN_VALUE;
    for (int i = 1; i <= nums.length; i++) {
      while (!deque.isEmpty() && deque.peekFirst() < i - k) {
        deque.pollFirst();
      }
      best = Math.max(best, prefix[i] - prefix[deque.peekFirst()]);
      while (!deque.isEmpty() && prefix[deque.peekLast()] >= prefix[i]) {
        deque.pollLast();
      }
      deque.offerLast(i);
    }
    return (int) best;
  }

  /**
   * Solves Jump Game VI using dynamic programming with a sliding-window maximum.
   *
   * @param nums score values
   * @param k maximum jump length
   * @return maximum obtainable score at the last index
   */
  public int jumpGameVI(int[] nums, int k) {
    int n = nums.length;
    int[] dp = new int[n];
    dp[0] = nums[0];
    Deque<Integer> deque = new ArrayDeque<>();
    deque.offer(0);
    for (int i = 1; i < n; i++) {
      while (!deque.isEmpty() && deque.peekFirst() < i - k) {
        deque.pollFirst();
      }
      dp[i] = nums[i] + dp[deque.peekFirst()];
      while (!deque.isEmpty() && dp[deque.peekLast()] <= dp[i]) {
        deque.pollLast();
      }
      deque.offerLast(i);
    }
    return dp[n - 1];
  }
}
