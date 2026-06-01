package algo.stackqueue;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MonotonicDequeTest {
  private final MonotonicDeque.Solution solution = new MonotonicDeque.Solution();

  @Test
  void slidingWindowMaxHandlesStandardAndInvalidWindowSizes() {
    assertArrayEquals(
        new int[] {3, 3, 5, 5, 6, 7},
        solution.slidingWindowMax(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3));
    assertArrayEquals(new int[] {11}, solution.slidingWindowMax(new int[] {9, 11}, 2));
    assertArrayEquals(new int[0], solution.slidingWindowMax(new int[] {1, 2}, 3));
    assertArrayEquals(new int[0], solution.slidingWindowMax(null, 2));
  }

  @Test
  void shortestSubarrayWithSumAtLeastKHandlesNegativesAndMissingAnswer() {
    assertEquals(1, solution.shortestSubarrayWithSumAtLeastK(new int[] {1}, 1));
    assertEquals(3, solution.shortestSubarrayWithSumAtLeastK(new int[] {2, -1, 2}, 3));
    assertEquals(-1, solution.shortestSubarrayWithSumAtLeastK(new int[] {1, 2}, 4));
    assertEquals(3, solution.shortestSubarrayWithSumAtLeastK(new int[] {84, -37, 32, 40, 95}, 167));
    assertEquals(-1, solution.shortestSubarrayWithSumAtLeastK(null, 5));
  }

  @Test
  void templateMethodsRemainUnimplemented() {
    MonotonicDeque template = new MonotonicDeque();

    assertThrows(UnsupportedOperationException.class, () -> template.slidingWindowMax(null, 1));
    assertThrows(
        UnsupportedOperationException.class,
        () -> template.shortestSubarrayWithSumAtLeastK(null, 1));
  }
}
