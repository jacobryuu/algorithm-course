package algo.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Two-pointers exercises / 2 ポインタ法の演習です。
 *
 * <p>Problems / 問題:
 *
 * <ul>
 *   <li>{@code twoSumSorted}: two indices in a sorted array.
 *   <li>{@code maxArea}: container with most water.
 *   <li>{@code threeSum}: all unique triplets whose sum is zero.
 *   <li>{@code reverseWords}: reverse word order while trimming extra spaces.
 * </ul>
 *
 * <p>Examples / 例:
 *
 * <pre>
 * twoSumSorted([2,7,11,15], 9) = [0,1]
 * maxArea([1,8,6,2,5,4,8,3,7]) = 49
 * reverseWords("  hello   world  ") = "world hello"
 * </pre>
 */
public class TwoPointers {

  /** Returns indices of a pair in a sorted array, or {@code [-1, -1]} if absent. */
  public int[] twoSumSorted(int[] numbers, int target) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns the maximum water container area. / 最大面積を返します。 */
  public int maxArea(int[] heights) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Returns all unique zero-sum triplets. 一意な 3 要素組を {@code int[][]} で返します。 */
  public int[][] threeSum(int[] numbers) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Reverses the order of words and removes extra spaces. / 単語順を反転し余分な空白を除去します。 */
  public String reverseWords(String text) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static class Solution extends TwoPointers {
    @Override
    public int[] twoSumSorted(int[] numbers, int target) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      int left = 0;
      int right = numbers.length - 1;
      while (left < right) {
        int sum = numbers[left] + numbers[right];
        if (sum == target) {
          return new int[] {left, right};
        }
        if (sum < target) {
          left++;
        } else {
          right--;
        }
      }
      return new int[] {-1, -1};
    }

    @Override
    public int maxArea(int[] heights) {
      Objects.requireNonNull(heights, "heights must not be null");
      int left = 0;
      int right = heights.length - 1;
      int best = 0;
      while (left < right) {
        int width = right - left;
        int height = Math.min(heights[left], heights[right]);
        best = Math.max(best, width * height);
        if (heights[left] <= heights[right]) {
          left++;
        } else {
          right--;
        }
      }
      return best;
    }

    @Override
    public int[][] threeSum(int[] numbers) {
      Objects.requireNonNull(numbers, "numbers must not be null");
      int[] sorted = Arrays.copyOf(numbers, numbers.length);
      Arrays.sort(sorted);
      List<int[]> triplets = new ArrayList<>();
      for (int i = 0; i < sorted.length - 2; i++) {
        if (i > 0 && sorted[i] == sorted[i - 1]) {
          continue;
        }
        int left = i + 1;
        int right = sorted.length - 1;
        while (left < right) {
          int sum = sorted[i] + sorted[left] + sorted[right];
          if (sum == 0) {
            triplets.add(new int[] {sorted[i], sorted[left], sorted[right]});
            left++;
            right--;
            while (left < right && sorted[left] == sorted[left - 1]) {
              left++;
            }
            while (left < right && sorted[right] == sorted[right + 1]) {
              right--;
            }
          } else if (sum < 0) {
            left++;
          } else {
            right--;
          }
        }
      }
      return triplets.toArray(new int[0][]);
    }

    @Override
    public String reverseWords(String text) {
      Objects.requireNonNull(text, "text must not be null");
      String trimmed = text.trim();
      if (trimmed.isEmpty()) {
        return "";
      }
      String[] words = trimmed.split("\s+");
      StringBuilder result = new StringBuilder();
      for (int i = words.length - 1; i >= 0; i--) {
        if (!result.isEmpty()) {
          result.append(' ');
        }
        result.append(words[i]);
      }
      return result.toString();
    }
  }
}
