package algo.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StringDPTest {
  private final StringDP dp = new StringDP();

  @Test
  void solvesClassicStringDpProblems() {
    assertTrue(dp.isInterleaving("aabcc", "dbbca", "aadbbcbcac"));
    assertFalse(dp.isInterleaving("aabcc", "dbbca", "aadbbbaccc"));
    assertEquals(4, dp.longestPalindromicSubsequence("bbbab"));
    assertEquals(1, dp.minCutPalindrome("aab"));
  }

  @Test
  void findsLongestPalindromicSubstring() {
    assertEquals("bab", dp.longestPalindromicSubstring("babad"));
    assertEquals("bb", dp.longestPalindromicSubstring("cbbd"));
  }
}
