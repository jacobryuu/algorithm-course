package algo.trie;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class TrieApplicationsTest {
  private final TrieApplications applications = new TrieApplications();

  @Test
  void findsWordsOnBoard() {
    char[][] board = {
      {'o', 'a', 'a', 'n'},
      {'e', 't', 'a', 'e'},
      {'i', 'h', 'k', 'r'},
      {'i', 'f', 'l', 'v'}
    };
    List<String> words = applications.findWords(board, new String[] {"oath", "pea", "eat", "rain"});
    words.sort(String::compareTo);
    assertIterableEquals(List.of("eat", "oath"), words);
  }

  @Test
  void computesMaximumXor() {
    assertEquals(28, applications.maximumXOR(new int[] {3, 10, 5, 25, 2, 8}));
    assertEquals(0, applications.maximumXOR(new int[] {7}));
  }

  @Test
  void countsDistinctSubstringsIncludingEmptySubstring() {
    assertEquals(4, applications.countDistinctSubstrings("ab"));
    assertEquals(6, applications.countDistinctSubstrings("aba"));
  }
}
