package algo.dpopt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConvexHullTrickTest {

  private final ConvexHullTrick cht = new ConvexHullTrick();

  @Test
  void optimizesLinearAndQuadraticTransitions() {
    assertEquals(16L, cht.minCostJumping(new int[] {1, 3, 6}, new int[] {5, 2, 4}));
    assertEquals(14L, cht.slopeOptimizationDP(new int[] {1, 2, 3}));
  }
}
