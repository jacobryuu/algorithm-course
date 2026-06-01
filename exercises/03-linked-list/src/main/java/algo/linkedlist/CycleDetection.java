package algo.linkedlist;

/** Template and reference solutions for linked list cycle detection. */
public class CycleDetection {

  /**
   * Determines whether the list contains a cycle.
   *
   * @param head list head
   * @return {@code true} when a cycle exists
   */
  public boolean hasCycle(ListNode head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Finds the first node in the cycle.
   *
   * @param head list head
   * @return cycle start node, or {@code null} when no cycle exists
   */
  public ListNode detectCycleStart(ListNode head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Computes the length of the cycle.
   *
   * @param head list head
   * @return cycle length, or {@code 0} when no cycle exists
   */
  public int cycleLength(ListNode head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working implementation of cycle detection exercises. */
  public static class Solution extends CycleDetection {
    @Override
    public boolean hasCycle(ListNode head) {
      return findMeetingNode(head) != null;
    }

    @Override
    public ListNode detectCycleStart(ListNode head) {
      ListNode meeting = findMeetingNode(head);
      if (meeting == null) {
        return null;
      }

      ListNode slow = head;
      ListNode fast = meeting;
      while (slow != fast) {
        slow = slow.next;
        fast = fast.next;
      }
      return slow;
    }

    @Override
    public int cycleLength(ListNode head) {
      ListNode meeting = findMeetingNode(head);
      if (meeting == null) {
        return 0;
      }

      int length = 1;
      ListNode current = meeting.next;
      while (current != meeting) {
        length++;
        current = current.next;
      }
      return length;
    }

    private ListNode findMeetingNode(ListNode head) {
      ListNode slow = head;
      ListNode fast = head;
      while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
          return slow;
        }
      }
      return null;
    }
  }
}
