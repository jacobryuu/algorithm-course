package algo.randomized;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class RandomizedAlgorithmsTest {
  private final RandomizedAlgorithms algorithms = new RandomizedAlgorithms();

  @Test
  void sortsAndSelects() {
    assertArrayEquals(
        new int[] {1, 2, 3, 4, 5}, algorithms.randomizedQuickSort(new int[] {3, 5, 1, 4, 2}));
    assertEquals(3, algorithms.randomizedSelect(new int[] {7, 10, 4, 3, 20, 15}, 0));
  }

  @Test
  void samplesFromStream() {
    int[] stream = new int[] {1, 2, 3, 4, 5, 6, 7, 8};
    int[] sample = algorithms.reservoirSampling(stream, 3);
    assertEquals(3, sample.length);
    for (int value : sample) {
      boolean found = false;
      for (int candidate : stream) {
        if (candidate == value) {
          found = true;
          break;
        }
      }
      org.junit.jupiter.api.Assertions.assertTrue(found);
    }
    Arrays.sort(sample);
    assertArrayEquals(sample, Arrays.stream(sample).distinct().sorted().toArray());
  }
}
