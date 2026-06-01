package algo.unionfind;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UnionFindImplTest {
  @Test
  void unionsWithPathCompressionAndTracksComponents() {
    UnionFindImpl uf = new UnionFindImpl(5);
    uf.union(0, 1);
    uf.union(1, 2);
    uf.union(3, 4);

    assertTrue(uf.connected(0, 2));
    assertFalse(uf.connected(0, 4));
    assertEquals(2, uf.componentCount());
    assertEquals(uf.find(0), uf.find(2));
  }
}
