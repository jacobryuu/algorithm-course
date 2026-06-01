package algo.trie;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TrieImplTest {
  @Test
  void supportsInsertSearchAndPrefix() {
    TrieImpl trie = new TrieImpl();
    trie.insert("apple");
    trie.insert("app");
    trie.insert("apricot");

    assertTrue(trie.search("apple"));
    assertTrue(trie.search("app"));
    assertFalse(trie.search("ap"));
    assertTrue(trie.startsWith("apr"));
    assertFalse(trie.startsWith("axe"));
  }

  @Test
  void autocompletesInLexicographicOrder() {
    TrieImpl trie = new TrieImpl();
    trie.insert("dog");
    trie.insert("door");
    trie.insert("dorm");
    trie.insert("cat");

    assertIterableEquals(List.of("dog", "door", "dorm"), trie.autocomplete("do"));
    assertIterableEquals(List.of(), trie.autocomplete("z"));
  }

  @Test
  void computesLongestCommonPrefix() {
    TrieImpl trie = new TrieImpl();
    assertEquals("fl", trie.longestCommonPrefix(new String[] {"flower", "flow", "flight"}));
    assertEquals("", trie.longestCommonPrefix(new String[] {"dog", "racecar", "car"}));
    assertEquals("solo", trie.longestCommonPrefix(new String[] {"solo"}));
  }
}
