package algo.dpopt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MonotonicQueueDPTest {

  private final MonotonicQueueDP dp = new MonotonicQueueDP();

  @Test
  void solvesSlidingWindowDynamicPrograms() {
    assertEquals(5, dp.maxSumSubarrayOfSizeAtMostK(new int[] {2, -1, 2, 3, -4, 2}, 3));
    assertEquals(7, dp.jumpGameVI(new int[] {1, -1, -2, 4, -7, 3}, 2));
  }
}
