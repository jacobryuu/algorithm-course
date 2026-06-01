package algo.hashtable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HashTableImplTest {

  @Test
  void customHashMapSupportsPutGetUpdateAndNullKey() {
    HashTableImpl.CustomHashMap<String, Integer> map = new HashTableImpl.CustomHashMap<>();

    assertNull(map.put("one", 1));
    assertNull(map.put(null, 99));
    assertEquals(2, map.size());
    assertEquals(1, map.get("one"));
    assertEquals(99, map.get(null));
    assertEquals(1, map.put("one", 10));
    assertEquals(10, map.get("one"));
  }

  @Test
  void customHashMapRemovesEntriesAndReusesDeletedSlots() {
    HashTableImpl.CustomHashMap<Integer, String> map = new HashTableImpl.CustomHashMap<>(4);
    map.put(1, "a");
    map.put(17, "b");
    map.put(33, "c");

    assertEquals("b", map.remove(17));
    assertNull(map.get(17));
    assertEquals(2, map.size());

    map.put(49, "d");
    assertEquals("d", map.get(49));
    assertNull(map.remove(999));
  }

  @Test
  void customHashMapResizesAutomaticallyAndManually() {
    HashTableImpl.CustomHashMap<Integer, Integer> map = new HashTableImpl.CustomHashMap<>(2);
    int initialCapacity = map.capacity();

    for (int i = 0; i < 20; i++) {
      map.put(i, i * i);
    }

    assertTrue(map.capacity() > initialCapacity);
    for (int i = 0; i < 20; i++) {
      assertEquals(i * i, map.get(i));
    }

    int expandedCapacity = map.capacity();
    map.resize(expandedCapacity * 2);
    assertEquals(expandedCapacity * 2, map.capacity());
    assertEquals(20, map.size());
  }

  @Test
  void customHashMapRejectsInvalidCapacities() {
    assertThrows(IllegalArgumentException.class, () -> new HashTableImpl.CustomHashMap<>(0));

    HashTableImpl.CustomHashMap<Integer, Integer> map = new HashTableImpl.CustomHashMap<>();
    map.put(1, 1);
    map.put(2, 2);
    assertThrows(IllegalArgumentException.class, () -> map.resize(1));
  }

  @Test
  void customHashMapTracksEmptyState() {
    HashTableImpl.CustomHashMap<Integer, Integer> map = new HashTableImpl.CustomHashMap<>();

    assertTrue(map.isEmpty());
    map.put(1, 1);
    assertFalse(map.isEmpty());
    map.remove(1);
    assertTrue(map.isEmpty());
  }
}
