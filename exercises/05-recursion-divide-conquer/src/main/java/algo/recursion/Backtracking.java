package algo.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Backtracking solutions for enumeration and constrained search problems. */
public final class Backtracking {

  private Backtracking() {}

  /**
   * Generates all unique permutations of the supplied values.
   *
   * @param values values to permute
   * @return all unique permutations
   */
  public static List<List<Integer>> permutations(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    int[] sorted = Arrays.copyOf(values, values.length);
    Arrays.sort(sorted);
    List<List<Integer>> result = new ArrayList<>();
    boolean[] used = new boolean[sorted.length];
    buildPermutations(sorted, used, new ArrayList<>(), result);
    return result;
  }

  /**
   * Generates all unique subsets of the supplied values.
   *
   * @param values values to combine
   * @return all unique subsets
   */
  public static List<List<Integer>> subsets(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    int[] sorted = Arrays.copyOf(values, values.length);
    Arrays.sort(sorted);
    List<List<Integer>> result = new ArrayList<>();
    buildSubsets(sorted, 0, new ArrayList<>(), result);
    return result;
  }

  /**
   * Generates all well-formed parenthesis strings for {@code n} pairs of parentheses.
   *
   * @param n number of pairs
   * @return all valid parenthesis strings
   */
  public static List<String> generateParentheses(int n) {
    if (n < 0) {
      throw new IllegalArgumentException("n must be non-negative");
    }
    List<String> result = new ArrayList<>();
    buildParentheses(n, 0, 0, new StringBuilder(), result);
    return result;
  }

  /**
   * Finds all unique combinations that sum to the target. Candidates may be reused.
   *
   * @param candidates candidate values
   * @param target target sum
   * @return all unique combinations producing the target
   */
  public static List<List<Integer>> combinationSum(int[] candidates, int target) {
    Objects.requireNonNull(candidates, "candidates must not be null");
    if (target < 0) {
      throw new IllegalArgumentException("target must be non-negative");
    }
    int[] sorted = Arrays.copyOf(candidates, candidates.length);
    Arrays.sort(sorted);
    List<List<Integer>> result = new ArrayList<>();
    buildCombinations(sorted, target, 0, new ArrayList<>(), result);
    return result;
  }

  private static void buildPermutations(
      int[] values, boolean[] used, List<Integer> current, List<List<Integer>> result) {
    if (current.size() == values.length) {
      result.add(new ArrayList<>(current));
      return;
    }
    for (int i = 0; i < values.length; i++) {
      if (used[i]) {
        continue;
      }
      if (i > 0 && values[i] == values[i - 1] && !used[i - 1]) {
        continue;
      }
      used[i] = true;
      current.add(values[i]);
      buildPermutations(values, used, current, result);
      current.remove(current.size() - 1);
      used[i] = false;
    }
  }

  private static void buildSubsets(
      int[] values, int index, List<Integer> current, List<List<Integer>> result) {
    result.add(new ArrayList<>(current));
    for (int i = index; i < values.length; i++) {
      if (i > index && values[i] == values[i - 1]) {
        continue;
      }
      current.add(values[i]);
      buildSubsets(values, i + 1, current, result);
      current.remove(current.size() - 1);
    }
  }

  private static void buildParentheses(
      int n, int open, int close, StringBuilder current, List<String> result) {
    if (current.length() == n * 2) {
      result.add(current.toString());
      return;
    }
    if (open < n) {
      current.append('(');
      buildParentheses(n, open + 1, close, current, result);
      current.deleteCharAt(current.length() - 1);
    }
    if (close < open) {
      current.append(')');
      buildParentheses(n, open, close + 1, current, result);
      current.deleteCharAt(current.length() - 1);
    }
  }

  private static void buildCombinations(
      int[] candidates,
      int remaining,
      int start,
      List<Integer> current,
      List<List<Integer>> result) {
    if (remaining == 0) {
      result.add(new ArrayList<>(current));
      return;
    }
    for (int i = start; i < candidates.length; i++) {
      if (i > start && candidates[i] == candidates[i - 1]) {
        continue;
      }
      int candidate = candidates[i];
      if (candidate > remaining) {
        break;
      }
      current.add(candidate);
      buildCombinations(candidates, remaining - candidate, i, current, result);
      current.remove(current.size() - 1);
    }
  }

  /** Template API for backtracking exercises. */
  public static final class Template {
    public java.util.List<java.util.List<Integer>> permutations(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }

    public java.util.List<java.util.List<Integer>> subsets(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }

    public java.util.List<String> generateParentheses(int n) {
      throw new UnsupportedOperationException("実装してください");
    }

    public java.util.List<java.util.List<Integer>> combinationSum(int[] candidates, int target) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
