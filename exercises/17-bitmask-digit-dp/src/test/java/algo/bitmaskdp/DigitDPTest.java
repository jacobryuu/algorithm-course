package algo.bitmaskdp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DigitDPTest {

  private final DigitDP dp = new DigitDP();

  @Test
  void countsNumbersUsingDigitDpIdeas() {
    assertEquals(91, dp.countNumbersWithUniqueDigits(2));
    assertEquals(20, dp.atMostNGivenDigitSet(new String[] {"1", "3", "5", "7"}, 100));
  }

  @Test
  void generatesSteppingNumbersInRange() {
    assertArrayEquals(
        new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 21}, dp.countSteppingNumbers(0, 21));
  }
}
