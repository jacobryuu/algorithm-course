package algo.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Array-backed min-heap implementation.
 *
 * <p>The {@link #heapify(int[])} operation runs in {@code O(n)} time, not {@code O(n log n)}. A
 * proof sketch is that most nodes are near the leaves and therefore move only a few levels. Summing
 * the work by node height gives {@code sum_{h>=0} (n / 2^(h+1)) * h = O(n) * sum_{h>=0} (h / 2^h) =
 * O(n)}.
 */
public class HeapImpl {
  private final List<Integer> heap = new ArrayList<>();

  /** Creates an empty min-heap. */
  public HeapImpl() {}

  /**
   * Creates a min-heap from the provided values.
   *
   * @param values values to heapify
   */
  public HeapImpl(int[] values) {
    heapify(values);
  }

  /**
   * Inserts a value into the heap.
   *
   * @param value value to insert
   */
  public void insert(int value) {
    heap.add(value);
    siftUp(heap.size() - 1);
  }

  /**
   * Returns the minimum value without removing it.
   *
   * @return the minimum value
   */
  public int peek() {
    ensureNotEmpty();
    return heap.get(0);
  }

  /**
   * Removes and returns the minimum value.
   *
   * @return the minimum value
   */
  public int extractMin() {
    ensureNotEmpty();
    int min = heap.get(0);
    int last = heap.remove(heap.size() - 1);
    if (!heap.isEmpty()) {
      heap.set(0, last);
      siftDown(0);
    }
    return min;
  }

  /**
   * Rebuilds this heap from the supplied array in linear time.
   *
   * @param values values to heapify
   */
  public void heapify(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    heap.clear();
    for (int value : values) {
      heap.add(value);
    }
    for (int i = parentIndex(heap.size() - 1); i >= 0; i--) {
      siftDown(i);
    }
  }

  /**
   * Returns a sorted ascending copy of the input using heap sort.
   *
   * @param values values to sort
   * @return sorted ascending array
   */
  public static int[] heapSort(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    HeapImpl minHeap = new HeapImpl(values);
    int[] sorted = new int[values.length];
    for (int i = 0; i < sorted.length; i++) {
      sorted[i] = minHeap.extractMin();
    }
    return sorted;
  }

  /**
   * Returns the number of elements in the heap.
   *
   * @return heap size
   */
  public int size() {
    return heap.size();
  }

  /**
   * Returns whether the heap is empty.
   *
   * @return {@code true} when empty
   */
  public boolean isEmpty() {
    return heap.isEmpty();
  }

  private void siftUp(int index) {
    int current = index;
    while (current > 0) {
      int parent = parentIndex(current);
      if (heap.get(parent) <= heap.get(current)) {
        return;
      }
      swap(parent, current);
      current = parent;
    }
  }

  private void siftDown(int index) {
    int current = index;
    while (true) {
      int left = leftChild(current);
      int right = rightChild(current);
      int smallest = current;

      if (left < heap.size() && heap.get(left) < heap.get(smallest)) {
        smallest = left;
      }
      if (right < heap.size() && heap.get(right) < heap.get(smallest)) {
        smallest = right;
      }
      if (smallest == current) {
        return;
      }
      swap(current, smallest);
      current = smallest;
    }
  }

  private void ensureNotEmpty() {
    if (heap.isEmpty()) {
      throw new NoSuchElementException("Heap is empty");
    }
  }

  private int parentIndex(int index) {
    return (index - 1) / 2;
  }

  private int leftChild(int index) {
    return index * 2 + 1;
  }

  private int rightChild(int index) {
    return index * 2 + 2;
  }

  private void swap(int first, int second) {
    int temp = heap.get(first);
    heap.set(first, heap.get(second));
    heap.set(second, temp);
  }

  /** Working solution class matching the course handout name. */
  public static class MinHeap extends HeapImpl {
    public MinHeap() {
      super();
    }

    public MinHeap(int[] values) {
      super(values);
    }
  }

  /** Template API for the binary heap exercise. */
  public static class Template {
    public void insert(int value) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int extractMin() {
      throw new UnsupportedOperationException("実装してください");
    }

    public int peek() {
      throw new UnsupportedOperationException("実装してください");
    }

    public void heapify(int[] values) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[] heapSort(int[] values) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
