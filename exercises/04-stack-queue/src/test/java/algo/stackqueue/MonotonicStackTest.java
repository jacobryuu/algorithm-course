package algo.stackqueue;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MonotonicStackTest {
  private final MonotonicStack.Solution solution = new MonotonicStack.Solution();

  @Test
  void nextGreaterElementHandlesIncreasingDecreasingAndEmptyInputs() {
    assertArrayEquals(
        new int[] {4, 2, 4, -1, -1}, solution.nextGreaterElement(new int[] {2, 1, 2, 4, 3}));
    assertArrayEquals(new int[] {-1, -1, -1}, solution.nextGreaterElement(new int[] {5, 4, 3}));
    assertArrayEquals(new int[0], solution.nextGreaterElement(new int[0]));
    assertArrayEquals(new int[0], solution.nextGreaterElement(null));
  }

  @Test
  void largestRectangleInHistogramHandlesTypicalAndEdgeCases() {
    assertEquals(10, solution.largestRectangleInHistogram(new int[] {2, 1, 5, 6, 2, 3}));
    assertEquals(4, solution.largestRectangleInHistogram(new int[] {2, 4}));
    assertEquals(0, solution.largestRectangleInHistogram(new int[0]));
    assertEquals(0, solution.largestRectangleInHistogram(null));
  }

  @Test
  void dailyTemperaturesHandlesMixedAndFlatTemperatures() {
    assertArrayEquals(
        new int[] {1, 1, 4, 2, 1, 1, 0, 0},
        solution.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
    assertArrayEquals(new int[] {0, 0, 0}, solution.dailyTemperatures(new int[] {70, 70, 70}));
    assertArrayEquals(new int[0], solution.dailyTemperatures(null));
  }

  @Test
  void trapRainWaterReturnsPerIndexWaterAmounts() {
    assertArrayEquals(
        new int[] {0, 0, 1, 0, 1, 2, 1, 0, 0, 1, 0, 0},
        solution.trapRainWater(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
    assertArrayEquals(new int[] {0, 0, 0}, solution.trapRainWater(new int[] {3, 2, 1}));
    assertArrayEquals(new int[0], solution.trapRainWater(new int[0]));
  }

  @Test
  void templateMethodsRemainUnimplemented() {
    MonotonicStack template = new MonotonicStack();

    assertThrows(UnsupportedOperationException.class, () -> template.nextGreaterElement(null));
    assertThrows(
        UnsupportedOperationException.class, () -> template.largestRectangleInHistogram(null));
    assertThrows(UnsupportedOperationException.class, () -> template.dailyTemperatures(null));
    assertThrows(UnsupportedOperationException.class, () -> template.trapRainWater(null));
  }
}
