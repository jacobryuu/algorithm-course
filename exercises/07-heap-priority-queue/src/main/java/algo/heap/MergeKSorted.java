package algo.heap;

import java.util.Comparator;
import java.util.Objects;
import java.util.PriorityQueue;

/** Priority-queue solutions for merging sorted collections and processing streaming medians. */
public class MergeKSorted {
  /**
   * Merges sorted arrays into one sorted array.
   *
   * @param arrays sorted arrays, optionally containing empty arrays
   * @return merged sorted array
   */
  public int[] mergeKSortedArrays(int[][] arrays) {
    Objects.requireNonNull(arrays, "arrays must not be null");

    int totalLength = 0;
    PriorityQueue<ArrayEntry> minHeap =
        new PriorityQueue<>(Comparator.comparingInt(entry -> entry.value));
    for (int arrayIndex = 0; arrayIndex < arrays.length; arrayIndex++) {
      int[] array = arrays[arrayIndex];
      if (array == null || array.length == 0) {
        continue;
      }
      totalLength += array.length;
      minHeap.offer(new ArrayEntry(arrayIndex, 0, array[0]));
    }

    int[] merged = new int[totalLength];
    int writeIndex = 0;
    while (!minHeap.isEmpty()) {
      ArrayEntry entry = minHeap.poll();
      merged[writeIndex++] = entry.value;
      int nextIndex = entry.elementIndex + 1;
      int[] source = arrays[entry.arrayIndex];
      if (nextIndex < source.length) {
        minHeap.offer(new ArrayEntry(entry.arrayIndex, nextIndex, source[nextIndex]));
      }
    }
    return merged;
  }

  /**
   * Merges sorted linked lists into one sorted list.
   *
   * @param lists sorted list heads
   * @return merged sorted head, or {@code null} when no nodes exist
   */
  public ListNode mergeKSortedLists(ListNode[] lists) {
    Objects.requireNonNull(lists, "lists must not be null");

    PriorityQueue<ListNode> minHeap =
        new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
    for (ListNode node : lists) {
      if (node != null) {
        minHeap.offer(node);
      }
    }

    ListNode dummy = new ListNode(0);
    ListNode tail = dummy;
    while (!minHeap.isEmpty()) {
      ListNode node = minHeap.poll();
      tail.next = new ListNode(node.val);
      tail = tail.next;
      if (node.next != null) {
        minHeap.offer(node.next);
      }
    }
    return dummy.next;
  }

  /**
   * Returns the running median after each inserted value from the stream.
   *
   * @param nums stream values in arrival order
   * @return median after each insertion
   */
  public double[] medianFromDataStream(int[] nums) {
    Objects.requireNonNull(nums, "nums must not be null");

    PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    PriorityQueue<Integer> upper = new PriorityQueue<>();
    double[] medians = new double[nums.length];

    for (int i = 0; i < nums.length; i++) {
      addNumber(nums[i], lower, upper);
      rebalance(lower, upper);
      medians[i] = median(lower, upper);
    }
    return medians;
  }

  private void addNumber(int value, PriorityQueue<Integer> lower, PriorityQueue<Integer> upper) {
    if (lower.isEmpty() || value <= lower.peek()) {
      lower.offer(value);
    } else {
      upper.offer(value);
    }
  }

  private void rebalance(PriorityQueue<Integer> lower, PriorityQueue<Integer> upper) {
    if (lower.size() > upper.size() + 1) {
      upper.offer(lower.poll());
    } else if (upper.size() > lower.size()) {
      lower.offer(upper.poll());
    }
  }

  private double median(PriorityQueue<Integer> lower, PriorityQueue<Integer> upper) {
    if (lower.size() == upper.size()) {
      return (lower.peek() + upper.peek()) / 2.0;
    }
    return lower.peek();
  }

  private static final class ArrayEntry {
    private final int arrayIndex;
    private final int elementIndex;
    private final int value;

    private ArrayEntry(int arrayIndex, int elementIndex, int value) {
      this.arrayIndex = arrayIndex;
      this.elementIndex = elementIndex;
      this.value = value;
    }
  }

  /** Template API for merge-k exercises. */
  public static class Template {
    public int[] mergeKSortedArrays(int[][] arrays) {
      throw new UnsupportedOperationException("実装してください");
    }

    public ListNode mergeKSortedLists(ListNode[] lists) {
      throw new UnsupportedOperationException("実装してください");
    }

    public double[] medianFromDataStream(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
