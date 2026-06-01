package algo.segtree;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinaryIndexedTreeTest {
  @Test
  void supportsPointUpdatesAndRangeQueries() {
    BinaryIndexedTree bit = new BinaryIndexedTree(5);
    bit.update(1, 2);
    bit.update(3, 5);
    bit.update(5, 1);

    assertEquals(7, bit.query(3));
    assertEquals(6, bit.rangeQuery(3, 5));
  }

  @Test
  void countsSmallerNumbersAfterSelf() {
    BinaryIndexedTree bit = new BinaryIndexedTree(0);
    assertArrayEquals(new int[] {2, 1, 1, 0}, bit.countSmaller(new int[] {5, 2, 6, 1}));
  }
}
