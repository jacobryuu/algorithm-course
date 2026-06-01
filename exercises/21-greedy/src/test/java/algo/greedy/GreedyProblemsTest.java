package algo.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GreedyProblemsTest {
  private final GreedyProblems problems = new GreedyProblems();

  @Test
  void solvesJumpGameVariants() {
    assertTrue(problems.canJump(new int[] {2, 3, 1, 1, 4}));
    assertFalse(problems.canJump(new int[] {3, 2, 1, 0, 4}));
    assertEquals(2, problems.minJumps(new int[] {2, 3, 1, 1, 4}));
  }

  @Test
  void computesLargestNumberAndRefuelingStops() {
    assertEquals(210, problems.largestNumber(new int[] {10, 2}));
    assertEquals(
        Integer.MAX_VALUE, problems.largestNumber(new int[] {999999999, 999999998, 999999997}));
    assertEquals(
        2, problems.minRefuelStops(100, 10, new int[][] {{10, 60}, {20, 30}, {30, 30}, {60, 40}}));
  }
}
