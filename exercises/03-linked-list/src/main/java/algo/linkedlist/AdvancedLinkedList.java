package algo.linkedlist;

/** Template and reference solutions for advanced linked list problems. */
public class AdvancedLinkedList {

  /**
   * Adds two numbers represented by linked lists in reverse digit order.
   *
   * @param first first number
   * @param second second number
   * @return resulting sum list
   */
  public ListNode addTwoNumbers(ListNode first, ListNode second) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Reorders a list to {@code L0 -> Ln -> L1 -> Ln-1 -> ...}.
   *
   * @param head list head to mutate in place
   */
  public void reorderList(ListNode head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Creates a deep copy of a linked list with random pointers.
   *
   * @param head original list head
   * @return copied list head
   */
  public Node copyRandomList(Node head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Node for lists that also include a random pointer. */
  public static class Node {
    public int val;
    public Node next;
    public Node random;

    /**
     * Creates a node with the given value.
     *
     * @param val node value
     */
    public Node(int val) {
      this(val, null, null);
    }

    /**
     * Creates a node with explicit pointers.
     *
     * @param val node value
     * @param next next node
     * @param random random node
     */
    public Node(int val, Node next, Node random) {
      this.val = val;
      this.next = next;
      this.random = random;
    }
  }

  /** Working implementation of the advanced linked list exercises. */
  public static class Solution extends AdvancedLinkedList {
    @Override
    public ListNode addTwoNumbers(ListNode first, ListNode second) {
      ListNode dummy = new ListNode(0);
      ListNode tail = dummy;
      ListNode left = first;
      ListNode right = second;
      int carry = 0;

      while (left != null || right != null || carry != 0) {
        int sum = carry;
        if (left != null) {
          sum += left.val;
          left = left.next;
        }
        if (right != null) {
          sum += right.val;
          right = right.next;
        }

        tail.next = new ListNode(sum % 10);
        tail = tail.next;
        carry = sum / 10;
      }

      return dummy.next;
    }

    @Override
    public void reorderList(ListNode head) {
      if (head == null || head.next == null) {
        return;
      }

      ListNode slow = head;
      ListNode fast = head;
      while (fast.next != null && fast.next.next != null) {
        slow = slow.next;
        fast = fast.next.next;
      }

      ListNode second = reverseHalf(slow.next);
      slow.next = null;

      ListNode first = head;
      while (second != null) {
        ListNode nextFirst = first.next;
        ListNode nextSecond = second.next;
        first.next = second;
        second.next = nextFirst;
        first = nextFirst;
        second = nextSecond;
      }
    }

    @Override
    public Node copyRandomList(Node head) {
      if (head == null) {
        return null;
      }

      Node current = head;
      while (current != null) {
        Node copy = new Node(current.val, current.next, null);
        current.next = copy;
        current = copy.next;
      }

      current = head;
      while (current != null) {
        if (current.random != null) {
          current.next.random = current.random.next;
        }
        current = current.next.next;
      }

      Node dummy = new Node(0);
      Node copyTail = dummy;
      current = head;
      while (current != null) {
        Node copy = current.next;
        current.next = copy.next;
        copyTail.next = copy;
        copyTail = copy;
        current = current.next;
      }

      return dummy.next;
    }

    private ListNode reverseHalf(ListNode head) {
      ListNode previous = null;
      ListNode current = head;
      while (current != null) {
        ListNode next = current.next;
        current.next = previous;
        previous = current;
        current = next;
      }
      return previous;
    }
  }
}
