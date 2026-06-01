package algo.heap;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeKSortedTest {
  private final MergeKSorted mergeKSorted = new MergeKSorted();

  @Test
  void mergeKSortedArraysMergesAllValuesInOrder() {
    int[] merged = mergeKSorted.mergeKSortedArrays(new int[][] {{1, 4, 5}, {1, 3, 4}, {2, 6}, {}});

    assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4, 5, 6}, merged);
  }

  @Test
  void mergeKSortedListsBuildsSortedList() {
    ListNode[] lists = {list(1, 4, 5), list(1, 3, 4), list(2, 6)};

    ListNode merged = mergeKSorted.mergeKSortedLists(lists);

    assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4, 5, 6}, toArray(merged));
  }

  @Test
  void mergeKSortedListsHandlesAllEmptyLists() {
    assertNull(mergeKSorted.mergeKSortedLists(new ListNode[] {null, null}));
  }

  @Test
  void medianFromDataStreamReturnsRunningMedian() {
    double[] medians = mergeKSorted.medianFromDataStream(new int[] {5, 15, 1, 3});

    assertArrayEquals(new double[] {5.0, 10.0, 5.0, 4.0}, medians, 1e-9);
  }

  private static ListNode list(int... values) {
    ListNode dummy = new ListNode(0);
    ListNode tail = dummy;
    for (int value : values) {
      tail.next = new ListNode(value);
      tail = tail.next;
    }
    return dummy.next;
  }

  private static int[] toArray(ListNode head) {
    List<Integer> values = new ArrayList<>();
    for (ListNode current = head; current != null; current = current.next) {
      values.add(current.val);
    }
    return values.stream().mapToInt(Integer::intValue).toArray();
  }
}
