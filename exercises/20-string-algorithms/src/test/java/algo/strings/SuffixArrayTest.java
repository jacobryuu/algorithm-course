package algo.strings;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SuffixArrayTest {
  private final SuffixArray suffixArray = new SuffixArray();

  @Test
  void buildsSuffixArrayAndLcp() {
    int[] sa = suffixArray.buildSuffixArray("banana");
    assertArrayEquals(new int[] {5, 3, 1, 0, 4, 2}, sa);
    assertArrayEquals(new int[] {1, 3, 0, 0, 2}, suffixArray.buildLCP("banana", sa));
  }

  @Test
  void computesRepeatedAndCommonSubstringLengths() {
    assertEquals(3, suffixArray.longestRepeatedSubstring("banana"));
    assertEquals(4, suffixArray.longestCommonSubstring("xabxac", "abcabxabcd"));
  }
}
