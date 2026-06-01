package algo.randomized;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SkipListTest {
  @Test
  void supportsSearchAddAndErase() {
    SkipList skipList = new SkipList();
    skipList.add(1);
    skipList.add(2);
    skipList.add(3);

    assertTrue(skipList.search(1));
    assertFalse(skipList.search(4));
    assertTrue(skipList.erase(2));
    assertFalse(skipList.search(2));
  }
}
