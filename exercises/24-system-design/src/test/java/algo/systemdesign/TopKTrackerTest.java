package algo.systemdesign;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopKTrackerTest {
  @Test
  void tracksMostFrequentItems() {
    TopKTracker tracker = new TopKTracker();
    tracker.add("api");
    tracker.add("db");
    tracker.add("api");
    tracker.add("cache");
    tracker.add("api");
    tracker.add("db");

    assertIterableEquals(List.of("api", "db"), tracker.topK(2));
  }
}
