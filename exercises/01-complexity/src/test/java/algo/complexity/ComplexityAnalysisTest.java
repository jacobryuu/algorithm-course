package algo.complexity;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ComplexityAnalysisTest {

  @Test
  void templateMethodsThrowUnsupportedOperationException() {
    ComplexityAnalysis template = new ComplexityAnalysis();

    assertThrows(UnsupportedOperationException.class, () -> template.sumOfDivisors(12));
    assertThrows(UnsupportedOperationException.class, () -> template.fibonacci(10));
    assertThrows(UnsupportedOperationException.class, () -> template.twoSum(new int[] {2, 7}, 9));
    assertThrows(UnsupportedOperationException.class, () -> template.isPrime(97));
  }

  @Test
  void sumOfDivisorsUsesSquareRootEnumeration() {
    ComplexityAnalysis solution = new ComplexityAnalysis.Solution();

    assertEquals(1L, solution.sumOfDivisors(1));
    assertEquals(14L, solution.sumOfDivisors(13));
    assertEquals(91L, solution.sumOfDivisors(36));
  }

  @Test
  void fibonacciUsesMatrixExponentiation() {
    ComplexityAnalysis solution = new ComplexityAnalysis.Solution();

    assertEquals(0L, solution.fibonacci(0));
    assertEquals(1L, solution.fibonacci(1));
    assertEquals(55L, solution.fibonacci(10));
    assertEquals(12_586_269_025L, solution.fibonacci(50));
  }

  @Test
  void fibonacciRejectsOutOfRangeValues() {
    ComplexityAnalysis solution = new ComplexityAnalysis.Solution();

    assertThrows(IllegalArgumentException.class, () -> solution.fibonacci(-1));
    assertThrows(IllegalArgumentException.class, () -> solution.fibonacci(93));
  }

  @Test
  void twoSumFindsIndicesOrReportsMissingPair() {
    ComplexityAnalysis solution = new ComplexityAnalysis.Solution();

    assertArrayEquals(new int[] {0, 1}, solution.twoSum(new int[] {2, 7, 11, 15}, 9));
    assertArrayEquals(new int[] {1, 2}, solution.twoSum(new int[] {3, 2, 4}, 6));
    assertArrayEquals(new int[] {-1, -1}, solution.twoSum(new int[] {1, 2, 3}, 10));
  }

  @Test
  void isPrimeHandlesSmallAndLargeValues() {
    ComplexityAnalysis solution = new ComplexityAnalysis.Solution();

    assertFalse(solution.isPrime(0));
    assertFalse(solution.isPrime(1));
    assertTrue(solution.isPrime(2));
    assertTrue(solution.isPrime(97));
    assertFalse(solution.isPrime(341));
    assertTrue(solution.isPrime(2_305_843_009_213_693_951L));
    assertFalse(solution.isPrime(Long.MAX_VALUE));
  }
}
