package algo.hashtable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Common interview-style applications of hash tables. */
public final class HashApplications {

  private HashApplications() {}

  /**
   * Returns the length of the longest run of consecutive integers.
   *
   * @param values values to inspect
   * @return longest consecutive run length
   */
  public static int longestConsecutiveSequence(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    Set<Integer> unique = new HashSet<>();
    for (int value : values) {
      unique.add(value);
    }

    int best = 0;
    for (int value : unique) {
      if (unique.contains(value - 1)) {
        continue;
      }
      int current = value;
      int length = 1;
      while (unique.contains(current + 1)) {
        current++;
        length++;
      }
      best = Math.max(best, length);
    }
    return best;
  }

  /**
   * Groups words that are anagrams of each other.
   *
   * @param words words to group
   * @return grouped anagrams
   */
  public static List<List<String>> groupAnagrams(String[] words) {
    Objects.requireNonNull(words, "words must not be null");
    Map<String, List<String>> groups = new LinkedHashMap<>();
    for (String word : words) {
      Objects.requireNonNull(word, "words must not contain null elements");
      char[] chars = word.toCharArray();
      Arrays.sort(chars);
      String key = new String(chars);
      groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
    }
    return new ArrayList<>(groups.values());
  }

  /**
   * Returns the {@code k} most frequent values, ordered by descending frequency and then ascending
   * value.
   *
   * @param values values to inspect
   * @param k number of results to return
   * @return top {@code k} frequent values
   */
  public static List<Integer> topKFrequent(int[] values, int k) {
    Objects.requireNonNull(values, "values must not be null");
    if (k <= 0) {
      return List.of();
    }
    Map<Integer, Integer> frequencies = new HashMap<>();
    for (int value : values) {
      frequencies.merge(value, 1, Integer::sum);
    }
    return frequencies.entrySet().stream()
        .sorted(
            Comparator.<Map.Entry<Integer, Integer>>comparingInt(Map.Entry::getValue)
                .reversed()
                .thenComparingInt(Map.Entry::getKey))
        .limit(k)
        .map(Map.Entry::getKey)
        .toList();
  }

  /**
   * Returns whether the pattern bijectively matches the words in the sentence.
   *
   * @param pattern pattern characters
   * @param sentence sentence containing whitespace-separated words
   * @return {@code true} when the pattern matches the sentence
   */
  public static boolean wordPattern(String pattern, String sentence) {
    Objects.requireNonNull(pattern, "pattern must not be null");
    Objects.requireNonNull(sentence, "sentence must not be null");
    String trimmed = sentence.trim();
    String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");
    if (pattern.length() != words.length) {
      return false;
    }

    Map<Character, String> charToWord = new HashMap<>();
    Map<String, Character> wordToChar = new HashMap<>();
    for (int i = 0; i < pattern.length(); i++) {
      char patternChar = pattern.charAt(i);
      String word = words[i];
      String assignedWord = charToWord.get(patternChar);
      Character assignedChar = wordToChar.get(word);
      if (assignedWord == null && assignedChar == null) {
        charToWord.put(patternChar, word);
        wordToChar.put(word, patternChar);
        continue;
      }
      if (!Objects.equals(assignedWord, word) || !Objects.equals(assignedChar, patternChar)) {
        return false;
      }
    }
    return true;
  }

  /** Template API for hash-table applications. */
  public static final class Template {
    public int longestConsecutiveSequence(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }

    public java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[] topKFrequent(int[] nums, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public boolean wordPattern(String pattern, String s) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
