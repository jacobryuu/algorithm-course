package algo.trie;

import java.util.ArrayList;
import java.util.List;

public class TrieApplications {
  public List<String> findWords(char[][] board, String[] words) {
    List<String> result = new ArrayList<>();
    if (board == null
        || board.length == 0
        || board[0].length == 0
        || words == null
        || words.length == 0) {
      return result;
    }
    WordNode root = new WordNode();
    for (String word : words) {
      if (word != null && !word.isEmpty()) {
        WordNode current = root;
        for (char ch : word.toCharArray()) {
          int idx = ch - 'a';
          if (current.children[idx] == null) {
            current.children[idx] = new WordNode();
          }
          current = current.children[idx];
        }
        current.word = word;
      }
    }
    for (int r = 0; r < board.length; r++) {
      for (int c = 0; c < board[0].length; c++) {
        dfs(board, r, c, root, result);
      }
    }
    return result;
  }

  public int maximumXOR(int[] nums) {
    if (nums == null || nums.length == 0) {
      return 0;
    }
    BitNode root = new BitNode();
    for (int num : nums) {
      BitNode current = root;
      for (int bit = 31; bit >= 0; bit--) {
        int value = (num >>> bit) & 1;
        if (current.children[value] == null) {
          current.children[value] = new BitNode();
        }
        current = current.children[value];
      }
    }
    int best = 0;
    for (int num : nums) {
      BitNode current = root;
      int candidate = 0;
      for (int bit = 31; bit >= 0; bit--) {
        int value = (num >>> bit) & 1;
        int desired = value ^ 1;
        if (current.children[desired] != null) {
          candidate |= 1 << bit;
          current = current.children[desired];
        } else {
          current = current.children[value];
        }
      }
      best = Math.max(best, candidate);
    }
    return best;
  }

  public int countDistinctSubstrings(String s) {
    if (s == null) {
      throw new IllegalArgumentException("s must not be null");
    }
    SubstringNode root = new SubstringNode();
    int count = 1;
    for (int i = 0; i < s.length(); i++) {
      SubstringNode current = root;
      for (int j = i; j < s.length(); j++) {
        char ch = s.charAt(j);
        if (!current.children.containsKey(ch)) {
          current.children.put(ch, new SubstringNode());
          count++;
        }
        current = current.children.get(ch);
      }
    }
    return count;
  }

  private void dfs(char[][] board, int r, int c, WordNode node, List<String> result) {
    if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
      return;
    }
    char ch = board[r][c];
    if (ch == '#') {
      return;
    }
    WordNode next = node.children[ch - 'a'];
    if (next == null) {
      return;
    }
    if (next.word != null) {
      result.add(next.word);
      next.word = null;
    }
    board[r][c] = '#';
    dfs(board, r + 1, c, next, result);
    dfs(board, r - 1, c, next, result);
    dfs(board, r, c + 1, next, result);
    dfs(board, r, c - 1, next, result);
    board[r][c] = ch;
  }

  private static final class WordNode {
    private final WordNode[] children = new WordNode[26];
    private String word;
  }

  private static final class BitNode {
    private final BitNode[] children = new BitNode[2];
  }

  private static final class SubstringNode {
    private final java.util.Map<Character, SubstringNode> children = new java.util.HashMap<>();
  }
}
