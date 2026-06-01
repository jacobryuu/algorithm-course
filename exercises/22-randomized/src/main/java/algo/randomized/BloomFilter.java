package algo.randomized;

import java.util.BitSet;

public class BloomFilter {
  private final BitSet bits;
  private final int bitSize;
  private final int hashCount;

  public BloomFilter(int expectedItems, double falsePositiveRate) {
    this.bitSize =
        Math.max(
            1,
            (int)
                Math.ceil(
                    -(expectedItems * Math.log(falsePositiveRate)) / (Math.log(2) * Math.log(2))));
    this.hashCount =
        Math.max(1, (int) Math.round((bitSize / (double) expectedItems) * Math.log(2)));
    this.bits = new BitSet(bitSize);
  }

  public void add(String item) {
    for (int i = 0; i < hashCount; i++) {
      bits.set(hash(item, i));
    }
  }

  public boolean mightContain(String item) {
    for (int i = 0; i < hashCount; i++) {
      if (!bits.get(hash(item, i))) {
        return false;
      }
    }
    return true;
  }

  private int hash(String item, int seed) {
    int hash = 0x9e3779b9 * (seed + 1);
    for (int i = 0; i < item.length(); i++) {
      hash ^= item.charAt(i) + 0x9e3779b9 + (hash << 6) + (hash >>> 2);
    }
    return Math.floorMod(hash, bitSize);
  }
}
