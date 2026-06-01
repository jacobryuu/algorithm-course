package algo.systemdesign;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TopKTracker {
  private final Map<String, Integer> counts = new ConcurrentHashMap<>();

  public void add(String item) {
    counts.merge(item, 1, Integer::sum);
  }

  public List<String> topK(int k) {
    return counts.entrySet().stream()
        .sorted(
            Comparator.<Map.Entry<String, Integer>>comparingInt(Map.Entry::getValue)
                .reversed()
                .thenComparing(Map.Entry::getKey))
        .limit(k)
        .map(Map.Entry::getKey)
        .toList();
  }
}
