package algo.segtree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SegmentTreeTest {
  @Test
  void supportsLazyRangeUpdatesAndQueries() {
    SegmentTree tree = new SegmentTree(new int[] {1, 2, 3, 4});
    assertEquals(10, tree.queryRange(0, 3));
    assertEquals(4, tree.queryMax(0, 3));

    tree.updateRange(1, 3, 2);

    assertEquals(16, tree.queryRange(0, 3));
    assertEquals(6, tree.queryMax(0, 3));
    assertEquals(11, tree.queryRange(2, 3));
  }
}
