package algo.linkedlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LinkedListOpsTest {
  private final LinkedListOps.Solution solution = new LinkedListOps.Solution();

  @Test
  void listNodeHelpersBuildLocateAndConvert() {
    ListNode head = ListNode.of(1, 2, 3, 4);

    assertArrayEquals(new int[] {1, 2, 3, 4}, ListNode.toArray(head));
    assertSame(head.next.next, ListNode.nodeAt(head, 2));
    assertNull(ListNode.nodeAt(head, 10));
  }

  @Test
  void reverseListHandlesEmptySingleAndMultipleNodes() {
    assertNull(solution.reverseList(null));
    assertArrayEquals(new int[] {7}, ListNode.toArray(solution.reverseList(ListNode.of(7))));
    assertArrayEquals(
        new int[] {4, 3, 2, 1}, ListNode.toArray(solution.reverseList(ListNode.of(1, 2, 3, 4))));
  }

  @Test
  void reverseKGroupHandlesExactAndPartialGroups() {
    assertArrayEquals(
        new int[] {2, 1, 4, 3, 5},
        ListNode.toArray(solution.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 2)));
    assertArrayEquals(
        new int[] {3, 2, 1, 4, 5},
        ListNode.toArray(solution.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 3)));
    assertArrayEquals(
        new int[] {1, 2, 3}, ListNode.toArray(solution.reverseKGroup(ListNode.of(1, 2, 3), 4)));
    assertArrayEquals(
        new int[] {1, 2, 3}, ListNode.toArray(solution.reverseKGroup(ListNode.of(1, 2, 3), 1)));
  }

  @Test
  void mergeTwoSortedListsHandlesDuplicatesAndNullInputs() {
    assertArrayEquals(
        new int[] {1, 1, 2, 3, 4, 4},
        ListNode.toArray(solution.mergeTwoSortedLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4))));
    assertArrayEquals(
        new int[] {0, 5}, ListNode.toArray(solution.mergeTwoSortedLists(null, ListNode.of(0, 5))));
    assertNull(solution.mergeTwoSortedLists(null, null));
  }

  @Test
  void mergeKListsHandlesMixedInputs() {
    ListNode[] lists = {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6), null};

    assertArrayEquals(
        new int[] {1, 1, 2, 3, 4, 4, 5, 6}, ListNode.toArray(solution.mergeKLists(lists)));
    assertNull(solution.mergeKLists(new ListNode[0]));
    assertNull(solution.mergeKLists(null));
  }

  @Test
  void templateMethodsRemainUnimplemented() {
    LinkedListOps template = new LinkedListOps();

    assertThrows(UnsupportedOperationException.class, () -> template.reverseList(null));
    assertThrows(UnsupportedOperationException.class, () -> template.reverseKGroup(null, 2));
    assertThrows(
        UnsupportedOperationException.class, () -> template.mergeTwoSortedLists(null, null));
    assertThrows(UnsupportedOperationException.class, () -> template.mergeKLists(null));
  }
}
