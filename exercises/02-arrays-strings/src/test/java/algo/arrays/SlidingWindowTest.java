package algo.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SlidingWindowTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    SlidingWindow template = new SlidingWindow();

    assertThrows(
        UnsupportedOperationException.class, () -> template.maxSubarraySum(new int[] {1, 2, 3}, 2));
    assertThrows(
        UnsupportedOperationException.class, () -> template.lengthOfLongestSubstring("abc"));
    assertThrows(
        UnsupportedOperationException.class, () -> template.minWindowSubstring("ABC", "A"));
    assertThrows(
        UnsupportedOperationException.class,
        () -> template.maxSlidingWindow(new int[] {1, 2, 3}, 2));
  }

  @Test
  void maxSubarraySumFindsBestFixedWindow() {
    SlidingWindow solution = new SlidingWindow.Solution();

    assertEquals(9L, solution.maxSubarraySum(new int[] {2, 1, 5, 1, 3, 2}, 3));
    assertEquals(-3L, solution.maxSubarraySum(new int[] {-1, -2, -3}, 2));
  }

  @Test
  void lengthOfLongestSubstringHandlesRepeatsAndEmptyInput() {
    SlidingWindow solution = new SlidingWindow.Solution();

    assertEquals(3, solution.lengthOfLongestSubstring("abcabcbb"));
    assertEquals(1, solution.lengthOfLongestSubstring("bbbbb"));
    assertEquals(0, solution.lengthOfLongestSubstring(""));
  }

  @Test
  void minWindowSubstringFindsShortestCoveringWindow() {
    SlidingWindow solution = new SlidingWindow.Solution();

    assertEquals("BANC", solution.minWindowSubstring("ADOBECODEBANC", "ABC"));
    assertEquals("", solution.minWindowSubstring("hello", "xyz"));
  }

  @Test
  void maxSlidingWindowProducesWindowMaximums() {
    SlidingWindow solution = new SlidingWindow.Solution();

    assertArrayEquals(
        new int[] {3, 3, 5, 5, 6, 7},
        solution.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3));
    assertArrayEquals(new int[] {4, 2}, solution.maxSlidingWindow(new int[] {4, 2}, 1));
  }
}
