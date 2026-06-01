package algo.hashtable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Rolling-hash based string algorithms. */
public final class RollingHash {
  private static final long MOD_ONE = 1_000_000_007L;
  private static final long MOD_TWO = 1_000_000_009L;
  private static final long BASE = 911_382_323L;

  private RollingHash() {}

  /**
   * Returns whether the pattern occurs in the text using Rabin-Karp.
   *
   * @param text text to search
   * @param pattern pattern to locate
   * @return {@code true} when the pattern exists in the text
   */
  public static boolean rabinKarpSearch(String text, String pattern) {
    return firstOccurrence(text, pattern) >= 0;
  }

  /**
   * Returns all occurrences of the pattern in the text using a rolling hash.
   *
   * @param text text to search
   * @param pattern pattern to locate
   * @return starting indices of all matches
   */
  public static List<Integer> allOccurrences(String text, String pattern) {
    Objects.requireNonNull(text, "text must not be null");
    Objects.requireNonNull(pattern, "pattern must not be null");
    List<Integer> result = new ArrayList<>();
    if (pattern.isEmpty()) {
      for (int i = 0; i <= text.length(); i++) {
        result.add(i);
      }
      return result;
    }
    if (pattern.length() > text.length()) {
      return result;
    }

    PrefixHash prefixHash = new PrefixHash(text);
    long[] patternHash = hashOf(pattern);
    int length = pattern.length();
    for (int start = 0; start <= text.length() - length; start++) {
      if (matches(prefixHash, text, patternHash, start, length, pattern)) {
        result.add(start);
      }
    }
    return result;
  }

  /**
   * Returns the length of the longest duplicate substring.
   *
   * @param text text to inspect
   * @return length of the longest duplicate substring
   */
  public static int longestDuplicateSubstring(String text) {
    Objects.requireNonNull(text, "text must not be null");
    if (text.length() < 2) {
      return 0;
    }

    PrefixHash prefixHash = new PrefixHash(text);
    int left = 1;
    int right = text.length() - 1;
    int best = 0;
    while (left <= right) {
      int mid = left + (right - left) / 2;
      if (hasDuplicateOfLength(text, prefixHash, mid)) {
        best = mid;
        left = mid + 1;
      } else {
        right = mid - 1;
      }
    }
    return best;
  }

  private static int firstOccurrence(String text, String pattern) {
    Objects.requireNonNull(text, "text must not be null");
    Objects.requireNonNull(pattern, "pattern must not be null");
    if (pattern.isEmpty()) {
      return 0;
    }
    if (pattern.length() > text.length()) {
      return -1;
    }

    PrefixHash prefixHash = new PrefixHash(text);
    long[] patternHash = hashOf(pattern);
    int length = pattern.length();
    for (int start = 0; start <= text.length() - length; start++) {
      if (matches(prefixHash, text, patternHash, start, length, pattern)) {
        return start;
      }
    }
    return -1;
  }

  private static boolean matches(
      PrefixHash prefixHash,
      String text,
      long[] patternHash,
      int start,
      int length,
      String pattern) {
    return prefixHash.hash(start, start + length, MOD_ONE) == patternHash[0]
        && prefixHash.hash(start, start + length, MOD_TWO) == patternHash[1]
        && text.regionMatches(start, pattern, 0, length);
  }

  private static boolean hasDuplicateOfLength(String text, PrefixHash prefixHash, int length) {
    Map<Long, List<Integer>> seen = new HashMap<>();
    for (int start = 0; start <= text.length() - length; start++) {
      long first = prefixHash.hash(start, start + length, MOD_ONE);
      long second = prefixHash.hash(start, start + length, MOD_TWO);
      long key = (first << 32) ^ second;
      List<Integer> indices = seen.computeIfAbsent(key, ignored -> new ArrayList<>());
      for (int previousStart : indices) {
        if (text.regionMatches(previousStart, text, start, length)) {
          return true;
        }
      }
      indices.add(start);
    }
    return false;
  }

  private static long[] hashOf(String value) {
    long first = 0L;
    long second = 0L;
    for (int i = 0; i < value.length(); i++) {
      int current = value.charAt(i);
      first = (first * BASE + current) % MOD_ONE;
      second = (second * BASE + current) % MOD_TWO;
    }
    return new long[] {first, second};
  }

  private static final class PrefixHash {
    private final long[] prefixOne;
    private final long[] prefixTwo;
    private final long[] powerOne;
    private final long[] powerTwo;

    private PrefixHash(String text) {
      int n = text.length();
      this.prefixOne = new long[n + 1];
      this.prefixTwo = new long[n + 1];
      this.powerOne = new long[n + 1];
      this.powerTwo = new long[n + 1];
      powerOne[0] = 1L;
      powerTwo[0] = 1L;
      for (int i = 0; i < n; i++) {
        int current = text.charAt(i);
        prefixOne[i + 1] = (prefixOne[i] * BASE + current) % MOD_ONE;
        prefixTwo[i + 1] = (prefixTwo[i] * BASE + current) % MOD_TWO;
        powerOne[i + 1] = (powerOne[i] * BASE) % MOD_ONE;
        powerTwo[i + 1] = (powerTwo[i] * BASE) % MOD_TWO;
      }
    }

    private long hash(int fromInclusive, int toExclusive, long mod) {
      if (mod == MOD_ONE) {
        return normalize(
            prefixOne[toExclusive]
                - (prefixOne[fromInclusive] * powerOne[toExclusive - fromInclusive]) % MOD_ONE,
            MOD_ONE);
      }
      return normalize(
          prefixTwo[toExclusive]
              - (prefixTwo[fromInclusive] * powerTwo[toExclusive - fromInclusive]) % MOD_TWO,
          MOD_TWO);
    }

    private long normalize(long value, long mod) {
      return value >= 0 ? value : value + mod;
    }
  }

  /** Template API for rolling-hash exercises. */
  public static final class Template {
    public boolean rabinKarpSearch(String text, String pattern) {
      throw new UnsupportedOperationException("実装してください");
    }

    public java.util.List<Integer> allOccurrences(String text, String pattern) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int longestDuplicateSubstring(String s) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
