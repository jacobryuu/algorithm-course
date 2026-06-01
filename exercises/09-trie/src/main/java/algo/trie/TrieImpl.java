package algo.trie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TrieImpl {
  private final Node root = new Node();

  public void insert(String word) {
    validate(word);
    Node current = root;
    for (char ch : word.toCharArray()) {
      current = current.children.computeIfAbsent(ch, ignored -> new Node());
    }
    current.isWord = true;
  }

  public boolean search(String word) {
    validate(word);
    Node node = traverse(word);
    return node != null && node.isWord;
  }

  public boolean startsWith(String prefix) {
    validate(prefix);
    return traverse(prefix) != null;
  }

  public List<String> autocomplete(String prefix) {
    validate(prefix);
    Node node = traverse(prefix);
    List<String> result = new ArrayList<>();
    if (node == null) {
      return result;
    }
    collect(node, new StringBuilder(prefix), result);
    return result;
  }

  public String longestCommonPrefix(String[] words) {
    if (words == null || words.length == 0) {
      return "";
    }
    TrieImpl trie = new TrieImpl();
    for (String word : words) {
      validate(word);
      if (word.isEmpty()) {
        return "";
      }
      trie.insert(word);
    }
    StringBuilder prefix = new StringBuilder();
    Node current = trie.root;
    while (!current.isWord && current.children.size() == 1) {
      Map.Entry<Character, Node> entry = current.children.entrySet().iterator().next();
      prefix.append(entry.getKey());
      current = entry.getValue();
    }
    return prefix.toString();
  }

  private Node traverse(String value) {
    Node current = root;
    for (char ch : value.toCharArray()) {
      current = current.children.get(ch);
      if (current == null) {
        return null;
      }
    }
    return current;
  }

  private void collect(Node node, StringBuilder path, List<String> result) {
    if (node.isWord) {
      result.add(path.toString());
    }
    for (Map.Entry<Character, Node> entry : node.children.entrySet()) {
      path.append(entry.getKey());
      collect(entry.getValue(), path, result);
      path.deleteCharAt(path.length() - 1);
    }
  }

  private static void validate(String value) {
    if (value == null) {
      throw new IllegalArgumentException("value must not be null");
    }
  }

  private static final class Node {
    private final TreeMap<Character, Node> children = new TreeMap<>();
    private boolean isWord;
  }
}
