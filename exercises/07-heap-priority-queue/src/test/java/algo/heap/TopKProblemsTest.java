package algo.heap;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class TopKProblemsTest {
  private final TopKProblems problems = new TopKProblems();

  @Test
  void topKFrequentElementsReturnsMostFrequentValues() {
    int[] result = problems.topKFrequentElements(new int[] {1, 1, 1, 2, 2, 3}, 2);
    Arrays.sort(result);

    assertArrayEquals(new int[] {1, 2}, result);
  }

  @Test
  void topKFrequentElementsRejectsImpossibleK() {
    assertThrows(
        IllegalArgumentException.class, () -> problems.topKFrequentElements(new int[] {1, 2}, 3));
  }

  @Test
  void findKthLargestReturnsCorrectRank() {
    assertEquals(5, problems.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
  }

  @Test
  void kClosestPointsReturnsPointsWithSmallestDistance() {
    int[][] result = problems.kClosestPoints(new int[][] {{1, 3}, {-2, 2}, {5, 8}}, 2);
    Arrays.sort(result, (a, b) -> Integer.compare(a[0], b[0]));

    assertArrayEquals(new int[][] {{-2, 2}, {1, 3}}, result);
  }

  @Test
  void kthLargestInStreamReturnsValueAsString() {
    assertEquals("4", problems.kthLargestInStream(new int[] {4, 5, 8, 2}, 3, 3));
    assertEquals("5", problems.kthLargestInStream(new int[] {4, 5, 8, 2}, 3, 10));
  }

  @Test
  void kthLargestInStreamSupportsCourseSignatureOrder() {
    assertEquals("4", problems.kthLargestInStream(3, new int[] {4, 5, 8, 2}, 3));
  }
}
