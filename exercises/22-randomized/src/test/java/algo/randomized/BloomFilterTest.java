package algo.randomized;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BloomFilterTest {
  @Test
  void storesAndQueriesItems() {
    BloomFilter filter = new BloomFilter(200, 0.05);
    for (int i = 0; i < 100; i++) {
      filter.add("item-" + i);
    }
    for (int i = 0; i < 100; i++) {
      assertTrue(filter.mightContain("item-" + i));
    }
  }

  @Test
  void keepsFalsePositiveRateReasonable() {
    BloomFilter filter = new BloomFilter(1000, 0.05);
    for (int i = 0; i < 1000; i++) {
      filter.add("known-" + i);
    }
    int falsePositives = 0;
    int trials = 1000;
    for (int i = 0; i < trials; i++) {
      if (filter.mightContain("unknown-" + i)) {
        falsePositives++;
      }
    }
    assertFalse(
        falsePositives > 120, "false positive rate was too high: " + falsePositives + "/" + trials);
  }
}
