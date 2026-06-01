package algo.segtree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SegmentTreeApplications {
  public int[] fallingSquares(int[][] positions) {
    Map<Integer, Integer> index = new HashMap<>();
    List<Integer> coords = new ArrayList<>();
    for (int[] position : positions) {
      coords.add(position[0]);
      coords.add(position[0] + position[1] - 1);
    }
    coords.sort(Integer::compareTo);
    int compressed = 0;
    for (int value : coords) {
      if (!index.containsKey(value)) {
        index.put(value, compressed++);
      }
    }
    MaxSegmentTree tree = new MaxSegmentTree(compressed);
    int[] answer = new int[positions.length];
    int global = 0;
    for (int i = 0; i < positions.length; i++) {
      int left = index.get(positions[i][0]);
      int right = index.get(positions[i][0] + positions[i][1] - 1);
      int height = tree.query(left, right) + positions[i][1];
      tree.update(left, right, height);
      global = Math.max(global, height);
      answer[i] = global;
    }
    return answer;
  }

  public int countRangeSum(int[] nums, int lower, int upper) {
    long[] prefix = new long[nums.length + 1];
    for (int i = 0; i < nums.length; i++) {
      prefix[i + 1] = prefix[i] + nums[i];
    }
    return (int) countRangeSum(prefix, 0, prefix.length, lower, upper);
  }

  public int reversePairs(int[] nums) {
    if (nums.length < 2) {
      return 0;
    }
    return reversePairs(nums, 0, nums.length - 1, new int[nums.length]);
  }

  private long countRangeSum(long[] prefix, int left, int right, int lower, int upper) {
    if (right - left <= 1) {
      return 0;
    }
    int mid = (left + right) >>> 1;
    long count =
        countRangeSum(prefix, left, mid, lower, upper)
            + countRangeSum(prefix, mid, right, lower, upper);
    int low = mid;
    int high = mid;
    long[] merged = new long[right - left];
    int index = 0;
    int i = left;
    int j = mid;
    while (i < mid) {
      while (low < right && prefix[low] - prefix[i] < lower) {
        low++;
      }
      while (high < right && prefix[high] - prefix[i] <= upper) {
        high++;
      }
      count += high - low;
      while (j < right && prefix[j] < prefix[i]) {
        merged[index++] = prefix[j++];
      }
      merged[index++] = prefix[i++];
    }
    while (j < right) {
      merged[index++] = prefix[j++];
    }
    System.arraycopy(merged, 0, prefix, left, merged.length);
    return count;
  }

  private int reversePairs(int[] nums, int left, int right, int[] temp) {
    if (left >= right) {
      return 0;
    }
    int mid = (left + right) >>> 1;
    int count = reversePairs(nums, left, mid, temp) + reversePairs(nums, mid + 1, right, temp);
    int j = mid + 1;
    for (int i = left; i <= mid; i++) {
      while (j <= right && (long) nums[i] > 2L * nums[j]) {
        j++;
      }
      count += j - (mid + 1);
    }
    int i = left;
    j = mid + 1;
    int k = left;
    while (i <= mid && j <= right) {
      temp[k++] = nums[i] <= nums[j] ? nums[i++] : nums[j++];
    }
    while (i <= mid) {
      temp[k++] = nums[i++];
    }
    while (j <= right) {
      temp[k++] = nums[j++];
    }
    System.arraycopy(temp, left, nums, left, right - left + 1);
    return count;
  }

  private static final class MaxSegmentTree {
    private final int[] tree;
    private final int[] lazy;
    private final int n;

    private MaxSegmentTree(int n) {
      this.n = n;
      this.tree = new int[Math.max(1, 4 * n)];
      this.lazy = new int[Math.max(1, 4 * n)];
    }

    private int query(int ql, int qr) {
      return query(1, 0, n - 1, ql, qr);
    }

    private void update(int ql, int qr, int value) {
      update(1, 0, n - 1, ql, qr, value);
    }

    private int query(int node, int left, int right, int ql, int qr) {
      if (ql <= left && right <= qr) {
        return tree[node];
      }
      push(node);
      int mid = (left + right) >>> 1;
      int result = 0;
      if (ql <= mid) {
        result = Math.max(result, query(node * 2, left, mid, ql, qr));
      }
      if (qr > mid) {
        result = Math.max(result, query(node * 2 + 1, mid + 1, right, ql, qr));
      }
      return result;
    }

    private void update(int node, int left, int right, int ql, int qr, int value) {
      if (ql <= left && right <= qr) {
        tree[node] = Math.max(tree[node], value);
        lazy[node] = Math.max(lazy[node], value);
        return;
      }
      push(node);
      int mid = (left + right) >>> 1;
      if (ql <= mid) {
        update(node * 2, left, mid, ql, qr, value);
      }
      if (qr > mid) {
        update(node * 2 + 1, mid + 1, right, ql, qr, value);
      }
      tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }

    private void push(int node) {
      if (lazy[node] == 0) {
        return;
      }
      tree[node * 2] = Math.max(tree[node * 2], lazy[node]);
      tree[node * 2 + 1] = Math.max(tree[node * 2 + 1], lazy[node]);
      lazy[node * 2] = Math.max(lazy[node * 2], lazy[node]);
      lazy[node * 2 + 1] = Math.max(lazy[node * 2 + 1], lazy[node]);
      lazy[node] = 0;
    }
  }
}
