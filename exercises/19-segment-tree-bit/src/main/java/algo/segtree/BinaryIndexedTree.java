package algo.segtree;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BinaryIndexedTree {
  private final int[] tree;
  private final int size;

  public BinaryIndexedTree(int n) {
    if (n < 0) {
      throw new IllegalArgumentException("n must be non-negative");
    }
    this.size = n;
    this.tree = new int[n + 1];
  }

  public void update(int i, int delta) {
    validateIndex(i);
    for (int index = i; index <= size; index += index & -index) {
      tree[index] += delta;
    }
  }

  public int query(int i) {
    int index = Math.max(0, Math.min(i, size));
    int sum = 0;
    for (; index > 0; index -= index & -index) {
      sum += tree[index];
    }
    return sum;
  }

  public int rangeQuery(int l, int r) {
    if (l > r) {
      return 0;
    }
    return query(r) - query(l - 1);
  }

  public int[] countSmaller(int[] nums) {
    int[] sorted = Arrays.copyOf(nums, nums.length);
    Arrays.sort(sorted);
    Map<Integer, Integer> rank = new HashMap<>();
    int next = 1;
    for (int value : sorted) {
      if (!rank.containsKey(value)) {
        rank.put(value, next++);
      }
    }
    BinaryIndexedTree bit = new BinaryIndexedTree(rank.size());
    int[] result = new int[nums.length];
    for (int i = nums.length - 1; i >= 0; i--) {
      int compressed = rank.get(nums[i]);
      result[i] = bit.query(compressed - 1);
      bit.update(compressed, 1);
    }
    return result;
  }

  private void validateIndex(int i) {
    if (i <= 0 || i > size) {
      throw new IllegalArgumentException("index must be in [1, n]");
    }
  }
}
