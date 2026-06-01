package algo.hashtable;

import java.util.Objects;

/** Hash table utilities, including a custom hash map implemented with open addressing. */
public final class HashTableImpl {

  private HashTableImpl() {}

  /**
   * A minimal hash map implementation backed by open addressing with linear probing.
   *
   * @param <K> key type
   * @param <V> value type
   */
  public static final class CustomHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Entry<K, V>[] table;
    private int size;
    private int usedSlots;
    private int threshold;

    /** Creates a map with the default capacity. */
    @SuppressWarnings("unchecked")
    public CustomHashMap() {
      this.table = (Entry<K, V>[]) new Entry[DEFAULT_CAPACITY];
      this.threshold = calculateThreshold(DEFAULT_CAPACITY);
    }

    /**
     * Creates a map with at least the requested initial capacity.
     *
     * @param initialCapacity requested initial capacity
     */
    @SuppressWarnings("unchecked")
    public CustomHashMap(int initialCapacity) {
      if (initialCapacity <= 0) {
        throw new IllegalArgumentException("initialCapacity must be positive");
      }
      int capacity = nextPowerOfTwo(initialCapacity);
      this.table = (Entry<K, V>[]) new Entry[capacity];
      this.threshold = calculateThreshold(capacity);
    }

    /**
     * Associates the key with the supplied value.
     *
     * @param key key to store
     * @param value value to store
     * @return the previously stored value, or {@code null}
     */
    public V put(K key, V value) {
      ensureCapacityForInsert();
      int index = indexFor(key, table.length);
      int firstDeleted = -1;

      while (true) {
        Entry<K, V> entry = table[index];
        if (entry == null) {
          int targetIndex = firstDeleted >= 0 ? firstDeleted : index;
          table[targetIndex] = new Entry<>(key, value);
          size++;
          if (firstDeleted < 0) {
            usedSlots++;
          }
          return null;
        }
        if (entry.deleted) {
          if (firstDeleted < 0) {
            firstDeleted = index;
          }
        } else if (Objects.equals(entry.key, key)) {
          V previous = entry.value;
          entry.value = value;
          return previous;
        }
        index = (index + 1) & (table.length - 1);
      }
    }

    /**
     * Returns the value associated with the key.
     *
     * @param key key to search for
     * @return stored value or {@code null}
     */
    public V get(K key) {
      int index = findIndex(key);
      return index >= 0 ? table[index].value : null;
    }

    /**
     * Removes the key from the map.
     *
     * @param key key to remove
     * @return removed value or {@code null}
     */
    public V remove(K key) {
      int index = findIndex(key);
      if (index < 0) {
        return null;
      }
      Entry<K, V> entry = table[index];
      entry.deleted = true;
      size--;
      return entry.value;
    }

    /**
     * Returns the number of stored key-value pairs.
     *
     * @return map size
     */
    public int size() {
      return size;
    }

    /**
     * Returns whether the map contains no entries.
     *
     * @return {@code true} when empty
     */
    public boolean isEmpty() {
      return size == 0;
    }

    /**
     * Returns the current backing-array capacity.
     *
     * @return current capacity
     */
    public int capacity() {
      return table.length;
    }

    /**
     * Rehashes the map into a new table with at least the requested capacity.
     *
     * @param newCapacity requested new capacity
     */
    public void resize(int newCapacity) {
      if (newCapacity <= 0) {
        throw new IllegalArgumentException("newCapacity must be positive");
      }
      int capacity = nextPowerOfTwo(newCapacity);
      if (calculateThreshold(capacity) < size) {
        throw new IllegalArgumentException("newCapacity is too small for current entries");
      }
      rehash(capacity);
    }

    private void ensureCapacityForInsert() {
      if (usedSlots + 1 > threshold) {
        rehash(table.length * 2);
      }
    }

    private void rehash(int newCapacity) {
      Entry<K, V>[] oldTable = table;
      @SuppressWarnings("unchecked")
      Entry<K, V>[] replacement = (Entry<K, V>[]) new Entry[newCapacity];
      table = replacement;
      size = 0;
      usedSlots = 0;
      threshold = calculateThreshold(newCapacity);

      for (Entry<K, V> entry : oldTable) {
        if (entry != null && !entry.deleted) {
          insertRehashed(entry.key, entry.value);
        }
      }
    }

    private void insertRehashed(K key, V value) {
      int index = indexFor(key, table.length);
      while (table[index] != null) {
        index = (index + 1) & (table.length - 1);
      }
      table[index] = new Entry<>(key, value);
      size++;
      usedSlots++;
    }

    private int findIndex(K key) {
      int index = indexFor(key, table.length);
      for (int probes = 0; probes < table.length; probes++) {
        Entry<K, V> entry = table[index];
        if (entry == null) {
          return -1;
        }
        if (!entry.deleted && Objects.equals(entry.key, key)) {
          return index;
        }
        index = (index + 1) & (table.length - 1);
      }
      return -1;
    }

    private static int indexFor(Object key, int capacity) {
      int hash = key == null ? 0 : key.hashCode();
      hash ^= (hash >>> 16);
      return hash & (capacity - 1);
    }

    private static int nextPowerOfTwo(int value) {
      int capacity = 1;
      while (capacity < value) {
        capacity <<= 1;
      }
      return capacity;
    }

    private static int calculateThreshold(int capacity) {
      return Math.max(1, (int) (capacity * LOAD_FACTOR));
    }

    private static final class Entry<K, V> {
      private final K key;
      private V value;
      private boolean deleted;

      private Entry(K key, V value) {
        this.key = key;
        this.value = value;
      }
    }
  }

  /** Template map API for the open-addressing hash-table exercise. */
  public static final class TemplateCustomHashMap<K, V> {
    public V put(K key, V value) {
      throw new UnsupportedOperationException("実装してください");
    }

    public V get(K key) {
      throw new UnsupportedOperationException("実装してください");
    }

    public V remove(K key) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int size() {
      throw new UnsupportedOperationException("実装してください");
    }

    public void resize() {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
