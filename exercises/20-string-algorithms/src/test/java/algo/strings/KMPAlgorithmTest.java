package algo.strings;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class KMPAlgorithmTest {
  private final KMPAlgorithm algorithm = new KMPAlgorithm();

  @Test
  void buildsFailureFunctionAndFindsOccurrences() {
    assertArrayEquals(
        new int[] {0, 0, 1, 2, 0, 1, 2, 3}, algorithm.buildFailureFunction("ababdaba"));
    assertIterableEquals(List.of(0, 2), algorithm.kmpSearch("ababa", "aba"));
  }

  @Test
  void computesLongestPalindromicPrefixLength() {
    assertEquals(7, algorithm.longestPalindromicPrefixLength("aacecaaa"));
    assertEquals(1, algorithm.longestPalindromicPrefixLength("abcd"));
    assertEquals(3, algorithm.longestPalindromicPrefixLength("aba"));
    // chars to prepend for LeetCode 214 = s.length() - longestPalindromicPrefixLength
    assertEquals(3, "abcd".length() - algorithm.longestPalindromicPrefixLength("abcd"));
  }
}
