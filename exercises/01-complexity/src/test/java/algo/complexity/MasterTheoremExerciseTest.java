package algo.complexity;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MasterTheoremExerciseTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    MasterTheoremExercise template = new MasterTheoremExercise();

    assertThrows(
        UnsupportedOperationException.class, () -> template.mergesortCount(new int[] {3, 1, 2}));
    assertThrows(
        UnsupportedOperationException.class,
        () -> template.strassenMultiply(new int[][] {{1}}, new int[][] {{1}}));
  }

  @Test
  void mergesortCountSortsAndCountsComparisons() {
    MasterTheoremExercise solution = new MasterTheoremExercise.Solution();
    int[] values = {3, 1, 2, 4};

    long comparisons = solution.mergesortCount(values);

    assertEquals(5L, comparisons);
    assertArrayEquals(new int[] {1, 2, 3, 4}, values);
  }

  @Test
  void mergesortCountHandlesEmptyArray() {
    MasterTheoremExercise solution = new MasterTheoremExercise.Solution();

    assertEquals(0L, solution.mergesortCount(new int[0]));
  }

  @Test
  void strassenMultiplyReturnsExpectedMultiplicationCounts() {
    MasterTheoremExercise solution = new MasterTheoremExercise.Solution();

    assertEquals(1L, solution.strassenMultiply(new int[][] {{2}}, new int[][] {{3}}));
    assertEquals(
        7L, solution.strassenMultiply(new int[][] {{1, 2}, {3, 4}}, new int[][] {{5, 6}, {7, 8}}));
    assertEquals(
        49L,
        solution.strassenMultiply(
            new int[][] {{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}},
            new int[][] {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}}));
  }

  @Test
  void strassenMultiplyRejectsInvalidSizes() {
    MasterTheoremExercise solution = new MasterTheoremExercise.Solution();

    assertThrows(
        IllegalArgumentException.class,
        () ->
            solution.strassenMultiply(
                new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][] {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
  }
}
