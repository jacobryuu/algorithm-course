package algo.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class HuffmanCodingTest {
  private final HuffmanCoding coding = new HuffmanCoding();

  @Test
  void encodesAndDecodesText() {
    Map<Character, String> codes = coding.buildHuffmanCodes("banana");
    String encoded = coding.encode("banana", codes);
    assertEquals("banana", coding.decode(encoded, codes));
    assertNotEquals(codes.get('a'), codes.get('b'));
  }
}
