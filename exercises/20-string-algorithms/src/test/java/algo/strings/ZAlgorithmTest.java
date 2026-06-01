package algo.strings;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class ZAlgorithmTest {
  private final ZAlgorithm algorithm = new ZAlgorithm();

  @Test
  void buildsZArrayAndSearches() {
    assertArrayEquals(
        new int[] {0, 1, 0, 0, 4, 1, 0, 0, 0, 3, 1, 0}, algorithm.zFunction("aabxaabxcaab"));
    assertIterableEquals(List.of(0, 2), algorithm.zSearch("ababa", "aba"));
  }

  @Test
  void findsSmallestPeriod() {
    assertEquals(2, algorithm.smallestPeriod("ababab"));
    assertEquals(3, algorithm.smallestPeriod("abcabcabc"));
    assertEquals(5, algorithm.smallestPeriod("abcde"));
  }
}
