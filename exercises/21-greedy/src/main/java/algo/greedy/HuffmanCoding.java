package algo.greedy;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {
  public Map<Character, String> buildHuffmanCodes(String text) {
    if (text.isEmpty()) {
      return Map.of();
    }
    Map<Character, Integer> frequency = new HashMap<>();
    for (char ch : text.toCharArray()) {
      frequency.merge(ch, 1, Integer::sum);
    }
    PriorityQueue<Node> pq =
        new PriorityQueue<>(
            (a, b) -> {
              if (a.frequency != b.frequency) {
                return Integer.compare(a.frequency, b.frequency);
              }
              return Character.compare(a.minChar, b.minChar);
            });
    for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
      pq.offer(new Node(entry.getValue(), entry.getKey(), null, null));
    }
    while (pq.size() > 1) {
      Node left = pq.poll();
      Node right = pq.poll();
      pq.offer(
          new Node(
              left.frequency + right.frequency,
              (char) Math.min(left.minChar, right.minChar),
              left,
              right));
    }
    Map<Character, String> codes = new HashMap<>();
    buildCodes(pq.poll(), "", codes);
    return codes;
  }

  public String encode(String text, Map<Character, String> codes) {
    StringBuilder encoded = new StringBuilder();
    for (char ch : text.toCharArray()) {
      encoded.append(codes.get(ch));
    }
    return encoded.toString();
  }

  public String decode(String encoded, Map<Character, String> codes) {
    TrieNode root = new TrieNode();
    for (Map.Entry<Character, String> entry : codes.entrySet()) {
      TrieNode current = root;
      for (char bit : entry.getValue().toCharArray()) {
        current =
            bit == '0'
                ? (current.zero = current.zero == null ? new TrieNode() : current.zero)
                : (current.one = current.one == null ? new TrieNode() : current.one);
      }
      current.value = entry.getKey();
    }
    StringBuilder decoded = new StringBuilder();
    TrieNode current = root;
    for (char bit : encoded.toCharArray()) {
      current = bit == '0' ? current.zero : current.one;
      if (current.value != null) {
        decoded.append(current.value);
        current = root;
      }
    }
    return decoded.toString();
  }

  private void buildCodes(Node node, String path, Map<Character, String> codes) {
    if (node.left == null && node.right == null) {
      codes.put(node.minChar, path.isEmpty() ? "0" : path);
      return;
    }
    buildCodes(node.left, path + '0', codes);
    buildCodes(node.right, path + '1', codes);
  }

  private static final class Node {
    private final int frequency;
    private final char minChar;
    private final Node left;
    private final Node right;

    private Node(int frequency, char minChar, Node left, Node right) {
      this.frequency = frequency;
      this.minChar = minChar;
      this.left = left;
      this.right = right;
    }
  }

  private static final class TrieNode {
    private TrieNode zero;
    private TrieNode one;
    private Character value;
  }
}
