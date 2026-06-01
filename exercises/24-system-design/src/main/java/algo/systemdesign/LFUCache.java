package algo.systemdesign;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LFUCache {
  private final int capacity;
  private int minFrequency;
  private final Map<Integer, Integer> values = new HashMap<>();
  private final Map<Integer, Integer> frequencies = new HashMap<>();
  private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

  public LFUCache(int capacity) {
    this.capacity = capacity;
  }

  public int get(int key) {
    if (!values.containsKey(key)) {
      return -1;
    }
    touch(key);
    return values.get(key);
  }

  public void put(int key, int value) {
    if (capacity == 0) {
      return;
    }
    if (values.containsKey(key)) {
      values.put(key, value);
      touch(key);
      return;
    }
    if (values.size() == capacity) {
      LinkedHashSet<Integer> keys = buckets.get(minFrequency);
      int evict = keys.iterator().next();
      keys.remove(evict);
      values.remove(evict);
      frequencies.remove(evict);
    }
    values.put(key, value);
    frequencies.put(key, 1);
    buckets.computeIfAbsent(1, ignored -> new LinkedHashSet<>()).add(key);
    minFrequency = 1;
  }

  private void touch(int key) {
    int frequency = frequencies.get(key);
    LinkedHashSet<Integer> keys = buckets.get(frequency);
    keys.remove(key);
    if (keys.isEmpty() && minFrequency == frequency) {
      minFrequency++;
    }
    frequencies.put(key, frequency + 1);
    buckets.computeIfAbsent(frequency + 1, ignored -> new LinkedHashSet<>()).add(key);
  }
}
