package algo.heap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;

/** Heap-based solutions for classic top-k style problems. */
public class TopKProblems {
  /**
   * Returns the {@code k} most frequent elements.
   *
   * @param nums input numbers
   * @param k number of elements to return
   * @return array containing the {@code k} most frequent values
   */
  public int[] topKFrequentElements(int[] nums, int k) {
    Objects.requireNonNull(nums, "nums must not be null");
    if (k <= 0) {
      return new int[0];
    }

    Map<Integer, Integer> frequency = new HashMap<>();
    for (int num : nums) {
      frequency.merge(num, 1, Integer::sum);
    }
    if (k > frequency.size()) {
      throw new IllegalArgumentException("k exceeds number of unique elements");
    }

    PriorityQueue<int[]> minHeap =
        new PriorityQueue<>(
            (a, b) -> {
              if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
              }
              return Integer.compare(a[0], b[0]);
            });

    for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
      minHeap.offer(new int[] {entry.getKey(), entry.getValue()});
      if (minHeap.size() > k) {
        minHeap.poll();
      }
    }

    int[] result = new int[k];
    for (int i = k - 1; i >= 0; i--) {
      result[i] = minHeap.poll()[0];
    }
    return result;
  }

  /**
   * Returns the {@code k}th largest element.
   *
   * @param nums input numbers
   * @param k one-based rank from the largest side
   * @return kth largest element
   */
  public int findKthLargest(int[] nums, int k) {
    Objects.requireNonNull(nums, "nums must not be null");
    if (k <= 0 || k > nums.length) {
      throw new IllegalArgumentException("k must be between 1 and nums.length");
    }

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    for (int num : nums) {
      minHeap.offer(num);
      if (minHeap.size() > k) {
        minHeap.poll();
      }
    }
    return minHeap.peek();
  }

  /**
   * Returns the {@code k} points closest to the origin.
   *
   * @param points points as {@code [x, y]}
   * @param k number of points to return
   * @return closest points in any order
   */
  public int[][] kClosestPoints(int[][] points, int k) {
    Objects.requireNonNull(points, "points must not be null");
    if (k <= 0) {
      return new int[0][0];
    }
    if (k > points.length) {
      throw new IllegalArgumentException("k must not exceed number of points");
    }

    PriorityQueue<int[]> maxHeap =
        new PriorityQueue<>((a, b) -> Long.compare(distanceSquared(b), distanceSquared(a)));
    for (int[] point : points) {
      maxHeap.offer(Arrays.copyOf(point, point.length));
      if (maxHeap.size() > k) {
        maxHeap.poll();
      }
    }

    int[][] result = new int[k][2];
    for (int i = k - 1; i >= 0; i--) {
      result[i] = maxHeap.poll();
    }
    return result;
  }

  /**
   * Adds {@code val} to the stream and returns the current kth largest value as a string.
   *
   * @param nums existing stream values
   * @param k one-based rank from the largest side
   * @param val new value to add
   * @return kth largest value represented as a string
   */
  public String kthLargestInStream(int[] nums, int k, int val) {
    Objects.requireNonNull(nums, "nums must not be null");
    if (k <= 0 || k > nums.length + 1) {
      throw new IllegalArgumentException("k must be between 1 and stream size after insertion");
    }

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    for (int num : nums) {
      minHeap.offer(num);
      if (minHeap.size() > k) {
        minHeap.poll();
      }
    }
    minHeap.offer(val);
    if (minHeap.size() > k) {
      minHeap.poll();
    }
    return String.valueOf(minHeap.peek());
  }

  private long distanceSquared(int[] point) {
    long x = point[0];
    long y = point[1];
    return x * x + y * y;
  }

  /**
   * Adds {@code val} to the stream and returns the current kth largest value as a string. This
   * overload matches the course handout signature.
   *
   * @param k one-based rank from the largest side
   * @param nums existing stream values
   * @param val new value to add
   * @return kth largest value represented as a string
   */
  public String kthLargestInStream(int k, int[] nums, int val) {
    return kthLargestInStream(nums, k, val);
  }

  /** Template API for the top-k exercises. */
  public static class Template {
    public int[] topKFrequentElements(int[] nums, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int findKthLargest(int[] nums, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[][] kClosestPoints(int[][] points, int k) {
      throw new UnsupportedOperationException("実装してください");
    }

    public String kthLargestInStream(int k, int[] nums, int val) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
