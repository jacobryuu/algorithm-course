package algo.recursion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Test;

class BacktrackingTest {

  @Test
  void permutationsGeneratesUniquePermutations() {
    List<List<Integer>> permutations = Backtracking.permutations(new int[] {1, 1, 2});

    assertEquals(List.of(List.of(1, 1, 2), List.of(1, 2, 1), List.of(2, 1, 1)), permutations);
  }

  @Test
  void subsetsGeneratesPowerSetWithoutDuplicateSubsets() {
    List<List<Integer>> subsets = Backtracking.subsets(new int[] {1, 2, 2});

    assertEquals(
        List.of(List.of(), List.of(1), List.of(2), List.of(1, 2), List.of(2, 2), List.of(1, 2, 2)),
        sortNested(subsets));
  }

  @Test
  void generateParenthesesProducesCatalanCombinations() {
    assertIterableEquals(List.of(""), Backtracking.generateParentheses(0));
    assertIterableEquals(
        List.of("((()))", "(()())", "(())()", "()(())", "()()()"),
        Backtracking.generateParentheses(3));
  }

  @Test
  void generateParenthesesRejectsNegativeInput() {
    assertThrows(IllegalArgumentException.class, () -> Backtracking.generateParentheses(-1));
  }

  @Test
  void combinationSumFindsUniqueCombinations() {
    List<List<Integer>> combinations = Backtracking.combinationSum(new int[] {2, 3, 6, 7}, 7);

    assertEquals(List.of(List.of(2, 2, 3), List.of(7)), combinations);
  }

  @Test
  void combinationSumHandlesDuplicateCandidatesAndImpossibleTarget() {
    assertEquals(
        List.of(List.of(2, 2, 3), List.of(7)),
        Backtracking.combinationSum(new int[] {7, 2, 3, 2}, 7));
    assertEquals(List.of(), Backtracking.combinationSum(new int[] {5, 10}, 1));
    assertThrows(
        IllegalArgumentException.class, () -> Backtracking.combinationSum(new int[] {1, 2}, -1));
  }

  private static List<List<Integer>> sortNested(List<List<Integer>> values) {
    return values.stream()
        .sorted(
            Comparator.comparingInt((List<Integer> list) -> list.size())
                .thenComparing(Object::toString))
        .toList();
  }
}
