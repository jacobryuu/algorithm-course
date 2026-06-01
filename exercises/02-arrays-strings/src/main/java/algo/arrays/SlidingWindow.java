package algo.arrays;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Sliding-window exercises / スライディングウィンドウの演習です。
 *
 * <p>Examples / 例:
 *
 * <pre>
 * maxSubarraySum([2,1,5,1,3,2], 3) = 9
 * lengthOfLongestSubstring("abcabcbb") = 3
 * minWindowSubstring("ADOBECODEBANC", "ABC") = "BANC"
 * </pre>
 */
public class SlidingWindow {

  /** Returns the largest sum of any contiguous subarray of size {@code k}. */
  public long maxSubarraySum(int[] numbers, int k) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the length of the longest substring without repeated characters. */
  public int lengthOfLongestSubstring(String text) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the minimum window in {@code source} containing all chars of {@code target}. */
  public String minWindowSubstring(String source, String target) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the maximum value in every window of size {@code k}. */
  public int[] maxSlidingWindow(int[] numbers, int k) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static class Solution extends SlidingWindow {
    @Override
    public long maxSubarraySum(int[] numbers, int k) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      if (k <= 0 || k > numbers.length) {
        throw new IllegalArgumentException("k must be between 1 and the array length");
      }
      long windowSum = 0L;
      for (int i = 0; i < k; i++) {
        windowSum += numbers[i];
      }
      long best = windowSum;
      for (int right = k; right < numbers.length; right++) {
        windowSum += numbers[right] - numbers[right - k];
        best = Math.max(best, windowSum);
      }
      return best;
    }

    @Override
    public int lengthOfLongestSubstring(String text) {
      Objects.requireNonNull(text, "text must not be null");
      Map<Character, Integer> lastSeen = new HashMap<>();
      int left = 0;
      int best = 0;
      for (int right = 0; right < text.length(); right++) {
        char current = text.charAt(right);
        Integer previousIndex = lastSeen.put(current, right);
        if (previousIndex != null && previousIndex >= left) {
          left = previousIndex + 1;
        }
        best = Math.max(best, right - left + 1);
      }
      return best;
    }

    @Override
    public String minWindowSubstring(String source, String target) {
      Objects.requireNonNull(source, "source must not be null");
      Objects.requireNonNull(target, "target must not be null");
      if (target.isEmpty() || source.isEmpty() || target.length() > source.length()) {
        return "";
      }

      Map<Character, Integer> need = new HashMap<>();
      for (int i = 0; i < target.length(); i++) {
        char c = target.charAt(i);
        need.put(c, need.getOrDefault(c, 0) + 1);
      }

      Map<Character, Integer> window = new HashMap<>();
      int satisfied = 0;
      int bestStart = 0;
      int bestLength = Integer.MAX_VALUE;
      int left = 0;

      for (int right = 0; right < source.length(); right++) {
        char added = source.charAt(right);
        if (need.containsKey(added)) {
          int count = window.getOrDefault(added, 0) + 1;
          window.put(added, count);
          if (count == need.get(added)) {
            satisfied++;
          }
        }

        while (satisfied == need.size()) {
          int length = right - left + 1;
          if (length < bestLength) {
            bestLength = length;
            bestStart = left;
          }
          char removed = source.charAt(left++);
          if (need.containsKey(removed)) {
            int count = window.get(removed);
            if (count == need.get(removed)) {
              satisfied--;
            }
            if (count == 1) {
              window.remove(removed);
            } else {
              window.put(removed, count - 1);
            }
          }
        }
      }
      return bestLength == Integer.MAX_VALUE
          ? ""
          : source.substring(bestStart, bestStart + bestLength);
    }

    @Override
    public int[] maxSlidingWindow(int[] numbers, int k) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      if (k <= 0 || k > numbers.length) {
        throw new IllegalArgumentException("k must be between 1 and the array length");
      }
      Deque<Integer> deque = new ArrayDeque<>();
      int[] result = new int[numbers.length - k + 1];
      for (int i = 0; i < numbers.length; i++) {
        while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
          deque.pollFirst();
        }
        while (!deque.isEmpty() && numbers[deque.peekLast()] <= numbers[i]) {
          deque.pollLast();
        }
        deque.offerLast(i);
        if (i >= k - 1) {
          result[i - k + 1] = numbers[deque.peekFirst()];
        }
      }
      return result;
    }
  }
}
