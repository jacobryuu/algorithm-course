package algo.systemdesign;

import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.zip.CRC32;

public final class ConsistentHashing {
  private ConsistentHashing() {}

  public static class ConsistentHashRing {
    private final int virtualNodes;
    private final TreeMap<Long, String> ring = new TreeMap<>();
    private final Map<String, java.util.List<Long>> ownership = new HashMap<>();

    public ConsistentHashRing(int virtualNodes) {
      this.virtualNodes = virtualNodes;
    }

    public void addServer(String server) {
      java.util.List<Long> hashes =
          ownership.computeIfAbsent(server, ignored -> new java.util.ArrayList<>());
      for (int i = 0; i < virtualNodes; i++) {
        long hash = hash(server + "#" + i);
        ring.put(hash, server);
        hashes.add(hash);
      }
    }

    public void removeServer(String server) {
      java.util.List<Long> hashes = ownership.remove(server);
      if (hashes == null) {
        return;
      }
      for (long hash : hashes) {
        ring.remove(hash);
      }
    }

    public String getServer(String key) {
      if (ring.isEmpty()) {
        return null;
      }
      long hash = hash(key);
      SortedMap<Long, String> tail = ring.tailMap(hash);
      return tail.isEmpty() ? ring.firstEntry().getValue() : tail.get(tail.firstKey());
    }

    private long hash(String value) {
      CRC32 crc32 = new CRC32();
      crc32.update(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
      return crc32.getValue();
    }
  }
}
