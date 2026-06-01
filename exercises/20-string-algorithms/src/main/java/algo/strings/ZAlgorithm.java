package algo.strings;

import java.util.ArrayList;
import java.util.List;

public class ZAlgorithm {
  public int[] zFunction(String s) {
    int n = s.length();
    int[] z = new int[n];
    int left = 0;
    int right = 0;
    for (int i = 1; i < n; i++) {
      if (i <= right) {
        z[i] = Math.min(right - i + 1, z[i - left]);
      }
      while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
        z[i]++;
      }
      if (i + z[i] - 1 > right) {
        left = i;
        right = i + z[i] - 1;
      }
    }
    return z;
  }

  public List<Integer> zSearch(String text, String pattern) {
    List<Integer> result = new ArrayList<>();
    if (pattern.isEmpty()) {
      for (int i = 0; i <= text.length(); i++) {
        result.add(i);
      }
      return result;
    }
    String combined = pattern + "$" + text;
    int[] z = zFunction(combined);
    for (int i = pattern.length() + 1; i < combined.length(); i++) {
      if (z[i] >= pattern.length()) {
        result.add(i - pattern.length() - 1);
      }
    }
    return result;
  }

  public int smallestPeriod(String s) {
    int[] z = zFunction(s);
    for (int i = 1; i < s.length(); i++) {
      if (i + z[i] == s.length() && s.length() % i == 0) {
        return i;
      }
    }
    return s.length();
  }
}
