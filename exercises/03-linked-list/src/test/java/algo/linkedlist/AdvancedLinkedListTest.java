package algo.linkedlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import algo.linkedlist.AdvancedLinkedList.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AdvancedLinkedListTest {
  private final AdvancedLinkedList.Solution solution = new AdvancedLinkedList.Solution();

  @Test
  void addTwoNumbersHandlesCarryAndDifferentLengths() {
    assertArrayEquals(
        new int[] {7, 0, 8},
        ListNode.toArray(solution.addTwoNumbers(ListNode.of(2, 4, 3), ListNode.of(5, 6, 4))));
    assertArrayEquals(
        new int[] {0, 0, 0, 1},
        ListNode.toArray(solution.addTwoNumbers(ListNode.of(9, 9, 9), ListNode.of(1))));
    assertArrayEquals(
        new int[] {0}, ListNode.toArray(solution.addTwoNumbers(ListNode.of(0), ListNode.of(0))));
  }

  @Test
  void reorderListHandlesOddEvenAndShortLists() {
    ListNode odd = ListNode.of(1, 2, 3, 4, 5);
    solution.reorderList(odd);
    assertArrayEquals(new int[] {1, 5, 2, 4, 3}, ListNode.toArray(odd));

    ListNode even = ListNode.of(1, 2, 3, 4);
    solution.reorderList(even);
    assertArrayEquals(new int[] {1, 4, 2, 3}, ListNode.toArray(even));

    ListNode single = ListNode.of(42);
    solution.reorderList(single);
    assertArrayEquals(new int[] {42}, ListNode.toArray(single));

    solution.reorderList(null);
  }

  @Test
  void copyRandomListCreatesDeepCopyWithRandomPointers() {
    Node n1 = new Node(7);
    Node n2 = new Node(13);
    Node n3 = new Node(11);
    Node n4 = new Node(10);
    Node n5 = new Node(1);
    n1.next = n2;
    n2.next = n3;
    n3.next = n4;
    n4.next = n5;
    n2.random = n1;
    n3.random = n5;
    n4.random = n3;
    n5.random = n1;

    Node copy = solution.copyRandomList(n1);

    assertNotNull(copy);
    assertEquals(snapshot(n1), snapshot(copy));
    assertDistinctNodes(n1, copy);

    n1.val = 99;
    n2.random = n5;
    assertEquals(List.of("7:null", "13:0", "11:4", "10:2", "1:0"), snapshot(copy));
  }

  @Test
  void copyRandomListHandlesNullAndSelfRandomPointers() {
    assertNull(solution.copyRandomList(null));

    Node node = new Node(5);
    node.random = node;
    Node copy = solution.copyRandomList(node);
    assertNotSame(node, copy);
    assertEquals(5, copy.val);
    assertNotNull(copy.random);
    assertNotSame(node.random, copy.random);
    assertEquals(copy, copy.random);
  }

  @Test
  void templateMethodsRemainUnimplemented() {
    AdvancedLinkedList template = new AdvancedLinkedList();

    assertThrows(UnsupportedOperationException.class, () -> template.addTwoNumbers(null, null));
    assertThrows(UnsupportedOperationException.class, () -> template.reorderList(null));
    assertThrows(UnsupportedOperationException.class, () -> template.copyRandomList(null));
  }

  private List<String> snapshot(Node head) {
    List<Node> nodes = new ArrayList<>();
    Map<Node, Integer> indexByNode = new HashMap<>();
    Node current = head;
    int index = 0;
    while (current != null) {
      nodes.add(current);
      indexByNode.put(current, index++);
      current = current.next;
    }

    List<String> snapshot = new ArrayList<>();
    for (Node node : nodes) {
      Integer randomIndex = node.random == null ? null : indexByNode.get(node.random);
      snapshot.add(node.val + ":" + (randomIndex == null ? "null" : randomIndex));
    }
    return snapshot;
  }

  private void assertDistinctNodes(Node original, Node copy) {
    Node left = original;
    Node right = copy;
    while (left != null && right != null) {
      assertNotSame(left, right);
      left = left.next;
      right = right.next;
    }
    assertNull(left);
    assertNull(right);
  }
}
