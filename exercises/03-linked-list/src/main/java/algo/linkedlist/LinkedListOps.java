package algo.linkedlist;

import java.util.Comparator;
import java.util.PriorityQueue;

/** Template and reference solutions for core linked list operations. */
public class LinkedListOps {

  /**
   * Reverses a linked list.
   *
   * @param head list head
   * @return reversed list head
   */
  public ListNode reverseList(ListNode head) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Reverses nodes in groups of size {@code k}.
   *
   * @param head list head
   * @param k group size
   * @return transformed list head
   */
  public ListNode reverseKGroup(ListNode head, int k) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Merges two sorted linked lists.
   *
   * @param left first sorted list
   * @param right second sorted list
   * @return merged sorted list
   */
  public ListNode mergeTwoSortedLists(ListNode left, ListNode right) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Merges multiple sorted linked lists.
   *
   * @param lists array of sorted list heads
   * @return merged sorted list
   */
  public ListNode mergeKLists(ListNode[] lists) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working implementation of the linked list exercises. */
  public static class Solution extends LinkedListOps {
    @Override
    public ListNode reverseList(ListNode head) {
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

    @Override
    public ListNode reverseKGroup(ListNode head, int k) {
      if (head == null || k <= 1) {
        return head;
      }

      ListNode dummy = new ListNode(0, head);
      ListNode groupPrev = dummy;

      while (true) {
        ListNode kth = getKthNode(groupPrev, k);
        if (kth == null) {
          break;
        }

        ListNode groupNext = kth.next;
        ListNode prev = groupNext;
        ListNode current = groupPrev.next;
        while (current != groupNext) {
          ListNode next = current.next;
          current.next = prev;
          prev = current;
          current = next;
        }

        ListNode newGroupTail = groupPrev.next;
        groupPrev.next = kth;
        groupPrev = newGroupTail;
      }

      return dummy.next;
    }

    @Override
    public ListNode mergeTwoSortedLists(ListNode left, ListNode right) {
      ListNode dummy = new ListNode(0);
      ListNode tail = dummy;
      ListNode l1 = left;
      ListNode l2 = right;

      while (l1 != null && l2 != null) {
        if (l1.val <= l2.val) {
          tail.next = l1;
          l1 = l1.next;
        } else {
          tail.next = l2;
          l2 = l2.next;
        }
        tail = tail.next;
      }

      tail.next = l1 != null ? l1 : l2;
      return dummy.next;
    }

    @Override
    public ListNode mergeKLists(ListNode[] lists) {
      if (lists == null || lists.length == 0) {
        return null;
      }

      PriorityQueue<ListNode> heap = new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
      for (ListNode node : lists) {
        if (node != null) {
          heap.offer(node);
        }
      }

      ListNode dummy = new ListNode(0);
      ListNode tail = dummy;
      while (!heap.isEmpty()) {
        ListNode node = heap.poll();
        tail.next = node;
        tail = tail.next;
        if (node.next != null) {
          heap.offer(node.next);
        }
      }
      tail.next = null;
      return dummy.next;
    }

    private ListNode getKthNode(ListNode start, int k) {
      ListNode current = start;
      for (int i = 0; i < k && current != null; i++) {
        current = current.next;
      }
      return current;
    }
  }
}
