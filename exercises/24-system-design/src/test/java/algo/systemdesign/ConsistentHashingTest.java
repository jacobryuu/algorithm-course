package algo.systemdesign;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class ConsistentHashingTest {
  @Test
  void routesKeysThroughRing() {
    ConsistentHashing.ConsistentHashRing ring = new ConsistentHashing.ConsistentHashRing(10);
    ring.addServer("a");
    ring.addServer("b");
    String first = ring.getServer("user-1");
    assertNotNull(first);
    ring.removeServer(first);
    assertNotNull(ring.getServer("user-1"));
  }
}
