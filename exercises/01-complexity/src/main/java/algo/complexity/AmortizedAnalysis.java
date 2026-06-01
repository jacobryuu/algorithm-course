package algo.complexity;

/**
 * Amortized analysis exercise / 償却計算量の演習です。
 *
 * <p>The goal is to implement a dynamic array that doubles its capacity when full. 満杯になったら容量を 2
 * 倍にする動的配列を実装します。
 *
 * <p>Example / 例:
 *
 * <pre>
 * DynamicArray<Integer> array = new SolutionDynamicArray<>();
 * array.add(10);
 * array.add(20);
 * array.get(1) == 20
 * array.size() == 2
 * </pre>
 */
public class AmortizedAnalysis {

  /** Template API / テンプレート API。 */
  public static class DynamicArray<T> {

    /** Appends one value to the end / 末尾に値を追加します。 */
    public void append(T value) {
      throw new UnsupportedOperationException("実装してください");
    }

    /** Alias of append / append の別名です。 */
    public void add(T value) {
      throw new UnsupportedOperationException("実装してください");
    }

    /** Returns the value at index / 指定添字の値を返します。 */
    public T get(int index) {
      throw new UnsupportedOperationException("実装してください");
    }

    /** Returns current size / 現在の要素数を返します。 */
    public int size() {
      throw new UnsupportedOperationException("実装してください");
    }

    /** Returns current backing-array capacity / 内部配列の容量を返します。 */
    public int capacity() {
      throw new UnsupportedOperationException("実装してください");
    }

    /** Returns the accumulated primitive array-write/copy operations. 配列への書き込み・コピー回数の累計を返します。 */
    public long totalOperations() {
      throw new UnsupportedOperationException("実装してください");
    }
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static final class SolutionDynamicArray<T> extends DynamicArray<T> {
    private Object[] elements = new Object[1];
    private int size;
    private long totalOperations;

    @Override
    public void append(T value) {
      ensureCapacity(size + 1);
      elements[size++] = value;
      totalOperations++;
    }

    @Override
    public void add(T value) {
      append(value);
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {
      if (index < 0 || index >= size) {
        throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
      }
      return (T) elements[index];
    }

    @Override
    public int size() {
      return size;
    }

    @Override
    public int capacity() {
      return elements.length;
    }

    @Override
    public long totalOperations() {
      return totalOperations;
    }

    private void ensureCapacity(int minCapacity) {
      if (minCapacity <= elements.length) {
        return;
      }
      int newCapacity = elements.length;
      while (newCapacity < minCapacity) {
        newCapacity *= 2;
      }
      Object[] next = new Object[newCapacity];
      for (int i = 0; i < size; i++) {
        next[i] = elements[i];
        totalOperations++;
      }
      elements = next;
    }
  }
}
