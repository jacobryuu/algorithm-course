package algo.dp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ClassicDPTest {

  private final ClassicDP dp = new ClassicDP();

  @Test
  void solvesCommonSequenceProblems() {
    assertEquals(3, dp.longestCommonSubsequence("abcde", "ace"));
    assertEquals(4, dp.longestIncreasingSubsequence(new int[] {10, 9, 2, 5, 3, 7, 101, 18}));
    assertEquals(3, dp.editDistance("horse", "ros"));
  }

  @Test
  void wordBreakAcceptsAndRejectsProperly() {
    assertTrue(dp.wordBreak("leetcode", List.of("leet", "code")));
    assertFalse(dp.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
  }
}
