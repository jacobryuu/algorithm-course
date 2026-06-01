package algo.linkedlist;

/** Helper node for singly linked list exercises. */
public class ListNode {
  public int val;
  public ListNode next;

  /**
   * Creates a node with the given value.
   *
   * @param val node value
   */
  public ListNode(int val) {
    this(val, null);
  }

  /**
   * Creates a node with the given value and next pointer.
   *
   * @param val node value
   * @param next next node
   */
  public ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }

  /**
   * Builds a linked list from the given values.
   *
   * @param values values to place in order
   * @return head node, or {@code null} when empty
   */
  public static ListNode of(int... values) {
    if (values == null || values.length == 0) {
      return null;
    }

    ListNode dummy = new ListNode(0);
    ListNode tail = dummy;
    for (int value : values) {
      tail.next = new ListNode(value);
      tail = tail.next;
    }
    return dummy.next;
  }

  /**
   * Returns the node at the given zero-based index.
   *
   * @param head list head
   * @param index zero-based index
   * @return the node at {@code index}, or {@code null} when out of range
   */
  public static ListNode nodeAt(ListNode head, int index) {
    if (index < 0) {
      return null;
    }

    ListNode current = head;
    int currentIndex = 0;
    while (current != null && currentIndex < index) {
      current = current.next;
      currentIndex++;
    }
    return current;
  }

  /**
   * Converts a non-cyclic linked list into an array.
   *
   * @param head list head
   * @return array of node values
   */
  public static int[] toArray(ListNode head) {
    int length = length(head);
    int[] values = new int[length];
    ListNode current = head;
    for (int i = 0; i < length; i++) {
      values[i] = current.val;
      current = current.next;
    }
    return values;
  }

  /**
   * Counts the number of nodes in a non-cyclic list.
   *
   * @param head list head
   * @return node count
   */
  public static int length(ListNode head) {
    int length = 0;
    ListNode current = head;
    while (current != null) {
      length++;
      current = current.next;
    }
    return length;
  }

  /**
   * Connects the tail to the node at the given position to form a cycle.
   *
   * @param head list head
   * @param pos zero-based position to connect to, or a negative number for no cycle
   * @return the original head
   */
  public static ListNode connectCycle(ListNode head, int pos) {
    if (head == null || pos < 0) {
      return head;
    }

    ListNode tail = head;
    while (tail.next != null) {
      tail = tail.next;
    }

    tail.next = nodeAt(head, pos);
    return head;
  }
}
