package algo.strings;

import java.util.ArrayList;
import java.util.List;

public class KMPAlgorithm {
  public int[] buildFailureFunction(String pattern) {
    int[] failure = new int[pattern.length()];
    int j = 0;
    for (int i = 1; i < pattern.length(); i++) {
      while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
        j = failure[j - 1];
      }
      if (pattern.charAt(i) == pattern.charAt(j)) {
        failure[i] = ++j;
      }
    }
    return failure;
  }

  public List<Integer> kmpSearch(String text, String pattern) {
    List<Integer> result = new ArrayList<>();
    if (pattern.isEmpty()) {
      for (int i = 0; i <= text.length(); i++) {
        result.add(i);
      }
      return result;
    }
    int[] failure = buildFailureFunction(pattern);
    int j = 0;
    for (int i = 0; i < text.length(); i++) {
      while (j > 0 && text.charAt(i) != pattern.charAt(j)) {
        j = failure[j - 1];
      }
      if (text.charAt(i) == pattern.charAt(j)) {
        j++;
        if (j == pattern.length()) {
          result.add(i - pattern.length() + 1);
          j = failure[j - 1];
        }
      }
    }
    return result;
  }

  /**
   * Returns the length of the longest palindromic prefix of {@code s}.
   *
   * <p>Uses KMP on the concatenation {@code s + "#" + reverse(s)}. The failure function value at
   * the last position equals the length of the longest prefix of {@code s} that is also a
   * palindrome.
   *
   * <p>To solve LeetCode 214 (shortest palindrome by prepending), the number of characters to
   * prepend is {@code s.length() - longestPalindromicPrefixLength(s)}.
   */
  public int longestPalindromicPrefixLength(String s) {
    String reversed = new StringBuilder(s).reverse().toString();
    String combined = s + "#" + reversed;
    int[] failure = buildFailureFunction(combined);
    return failure[combined.length() - 1];
  }
}
