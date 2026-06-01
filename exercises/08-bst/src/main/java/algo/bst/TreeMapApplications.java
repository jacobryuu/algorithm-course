package algo.bst;

import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;

/** Ordered-map and ordered-set applications for BST-adjacent problems. */
public class TreeMapApplications {
  /**
   * Counts how many smaller numbers appear to the right of each element.
   *
   * @param nums input numbers
   * @return counts per index
   */
  public int[] countSmallerNumbers(int[] nums) {
    Objects.requireNonNull(nums, "nums must not be null");
    if (nums.length == 0) {
      return new int[0];
    }

    TreeMap<Integer, Integer> ranks = new TreeMap<>();
    for (int num : nums) {
      ranks.put(num, 0);
    }
    int rank = 1;
    for (Integer key : ranks.keySet()) {
      ranks.put(key, rank++);
    }

    FenwickTree tree = new FenwickTree(ranks.size());
    int[] result = new int[nums.length];
    for (int i = nums.length - 1; i >= 0; i--) {
      int currentRank = ranks.get(nums[i]);
      result[i] = tree.query(currentRank - 1);
      tree.update(currentRank, 1);
    }
    return result;
  }

  /**
   * Returns whether a pair exists within the given index and value bounds.
   *
   * @param nums input values
   * @param indexDiff maximum index distance
   * @param valueDiff maximum absolute value difference
   * @return {@code true} when a valid pair exists
   */
  public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
    Objects.requireNonNull(nums, "nums must not be null");
    if (indexDiff <= 0 || valueDiff < 0) {
      return false;
    }

    TreeSet<Long> window = new TreeSet<>();
    for (int i = 0; i < nums.length; i++) {
      long value = nums[i];
      Long candidate = window.ceiling(value - valueDiff);
      if (candidate != null && candidate <= value + valueDiff) {
        return true;
      }
      window.add(value);
      if (i >= indexDiff) {
        window.remove((long) nums[i - indexDiff]);
      }
    }
    return false;
  }

  /** Sliding-window median using two TreeMap-backed multisets. */
  public static class SlidingWindowMedian {
    /**
     * Computes the median for every window of size {@code k}.
     *
     * @param nums input numbers
     * @param k window size
     * @return medians for each window
     */
    public double[] medianSlidingWindow(int[] nums, int k) {
      Objects.requireNonNull(nums, "nums must not be null");
      if (k <= 0 || k > nums.length) {
        throw new IllegalArgumentException("k must be between 1 and nums.length");
      }

      DualMultiset multiset = new DualMultiset();
      double[] result = new double[nums.length - k + 1];

      for (int i = 0; i < nums.length; i++) {
        multiset.add(nums[i]);
        if (i >= k) {
          multiset.remove(nums[i - k]);
        }
        if (i >= k - 1) {
          result[i - k + 1] = multiset.median(k);
        }
      }
      return result;
    }
  }

  private static final class DualMultiset {
    private final TreeMap<Integer, Integer> lower = new TreeMap<>();
    private final TreeMap<Integer, Integer> upper = new TreeMap<>();
    private int lowerSize;
    private int upperSize;

    private void add(int value) {
      if (lowerSize == 0 || value <= lower.lastKey()) {
        add(lower, value);
        lowerSize++;
      } else {
        add(upper, value);
        upperSize++;
      }
      rebalance();
    }

    private void remove(int value) {
      if (lower.containsKey(value)) {
        remove(lower, value);
        lowerSize--;
      } else {
        remove(upper, value);
        upperSize--;
      }
      rebalance();
    }

    private double median(int windowSize) {
      if (windowSize % 2 == 1) {
        return lower.lastKey();
      }
      return ((long) lower.lastKey() + upper.firstKey()) / 2.0;
    }

    private void rebalance() {
      while (lowerSize > upperSize + 1) {
        int moved = lower.lastKey();
        remove(lower, moved);
        lowerSize--;
        add(upper, moved);
        upperSize++;
      }
      while (lowerSize < upperSize) {
        int moved = upper.firstKey();
        remove(upper, moved);
        upperSize--;
        add(lower, moved);
        lowerSize++;
      }
    }

    private void add(TreeMap<Integer, Integer> map, int value) {
      map.merge(value, 1, Integer::sum);
    }

    private void remove(TreeMap<Integer, Integer> map, int value) {
      Integer count = map.get(value);
      if (count == null) {
        return;
      }
      if (count == 1) {
        map.remove(value);
      } else {
        map.put(value, count - 1);
      }
    }
  }

  private static final class FenwickTree {
    private final int[] tree;

    private FenwickTree(int size) {
      this.tree = new int[size + 1];
    }

    private void update(int index, int delta) {
      for (int i = index; i < tree.length; i += i & -i) {
        tree[i] += delta;
      }
    }

    private int query(int index) {
      int sum = 0;
      for (int i = index; i > 0; i -= i & -i) {
        sum += tree[i];
      }
      return sum;
    }
  }

  /** Template API for TreeMap-based exercises. */
  public static class Template {
    public int[] countSmallerNumbers(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }

    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
      throw new UnsupportedOperationException("実装してください");
    }

    public static class TemplateSlidingWindowMedian {
      public double[] medianSlidingWindow(int[] nums, int k) {
        throw new UnsupportedOperationException("実装してください");
      }
    }
  }
}
