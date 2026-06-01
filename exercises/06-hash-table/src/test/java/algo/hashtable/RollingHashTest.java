package algo.hashtable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import org.junit.jupiter.api.Test;

class RollingHashTest {

  @Test
  void rabinKarpSearchDetectsPatternPresenceAndHandlesEdgeCases() {
    org.junit.jupiter.api.Assertions.assertTrue(
        RollingHash.rabinKarpSearch("hello world", "world"));
    org.junit.jupiter.api.Assertions.assertTrue(RollingHash.rabinKarpSearch("abc", ""));
    org.junit.jupiter.api.Assertions.assertFalse(RollingHash.rabinKarpSearch("abc", "abcd"));
    org.junit.jupiter.api.Assertions.assertFalse(RollingHash.rabinKarpSearch("abc", "cab"));
  }

  @Test
  void allOccurrencesReturnsEveryMatchIncludingOverlaps() {
    assertIterableEquals(java.util.List.of(0, 1, 2), RollingHash.allOccurrences("aaaa", "aa"));
    assertIterableEquals(java.util.List.of(0, 2), RollingHash.allOccurrences("ababa", "aba"));
    assertIterableEquals(java.util.List.of(0, 1, 2, 3), RollingHash.allOccurrences("abc", ""));
  }

  @Test
  void longestDuplicateSubstringReturnsLengthNotSubstring() {
    assertEquals(3, RollingHash.longestDuplicateSubstring("banana"));
    assertEquals(0, RollingHash.longestDuplicateSubstring("abcd"));
    assertEquals(4, RollingHash.longestDuplicateSubstring("aaaaa"));
    assertEquals(0, RollingHash.longestDuplicateSubstring("a"));
  }
}
