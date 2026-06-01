package algo.dpopt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DivideConquerOptTest {

  private final DivideConquerOpt opt = new DivideConquerOpt();

  @Test
  void partitionsArrayAndBuildsOptimalBst() {
    assertEquals(18L, opt.minCostPartition(new int[] {7, 2, 5, 10, 8}, 2));
    assertEquals(17, opt.optimalBST(new double[] {3, 3}, new double[] {1, 1, 1}, 2));
  }
}
