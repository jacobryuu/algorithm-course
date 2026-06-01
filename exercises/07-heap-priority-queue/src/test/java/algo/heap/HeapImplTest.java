package algo.heap;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class HeapImplTest {
  @Test
  void insertPeekAndExtractMaintainMinHeapOrder() {
    HeapImpl heap = new HeapImpl();

    heap.insert(5);
    heap.insert(2);
    heap.insert(8);
    heap.insert(1);

    assertEquals(1, heap.peek());
    assertEquals(1, heap.extractMin());
    assertEquals(2, heap.extractMin());
    assertEquals(5, heap.extractMin());
    assertEquals(8, heap.extractMin());
    assertEquals(0, heap.size());
  }

  @Test
  void heapifyBuildsWorkingHeapAndHeapSortReturnsSortedCopy() {
    HeapImpl heap = new HeapImpl();
    int[] values = {7, 3, 9, 1, 4, 8};

    heap.heapify(values);

    assertEquals(1, heap.peek());
    assertArrayEquals(new int[] {1, 3, 4, 7, 8, 9}, HeapImpl.heapSort(values));
    assertArrayEquals(new int[] {7, 3, 9, 1, 4, 8}, values);
  }

  @Test
  void emptyHeapOperationsThrow() {
    HeapImpl heap = new HeapImpl();

    assertThrows(NoSuchElementException.class, heap::peek);
    assertThrows(NoSuchElementException.class, heap::extractMin);
  }
}
