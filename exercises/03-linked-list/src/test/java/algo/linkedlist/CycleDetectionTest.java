package algo.linkedlist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CycleDetectionTest {
  private final CycleDetection.Solution solution = new CycleDetection.Solution();

  @Test
  void hasCycleDetectsPresenceOrAbsenceOfCycle() {
    assertFalse(solution.hasCycle(ListNode.of(1, 2, 3)));

    ListNode cyclic = ListNode.connectCycle(ListNode.of(1, 2, 3, 4), 1);
    assertTrue(solution.hasCycle(cyclic));
  }

  @Test
  void detectCycleStartFindsCorrectEntryNode() {
    ListNode head = ListNode.of(3, 2, 0, -4);
    ListNode entry = ListNode.nodeAt(head, 1);
    ListNode.connectCycle(head, 1);

    assertSame(entry, solution.detectCycleStart(head));
    assertNull(solution.detectCycleStart(ListNode.of(1, 2)));
  }

  @Test
  void cycleLengthHandlesNoCycleSelfCycleAndLongerCycle() {
    assertEquals(0, solution.cycleLength(ListNode.of(1, 2, 3)));

    ListNode selfCycle = new ListNode(9);
    selfCycle.next = selfCycle;
    assertEquals(1, solution.cycleLength(selfCycle));

    ListNode longerCycle = ListNode.connectCycle(ListNode.of(1, 2, 3, 4, 5), 2);
    assertEquals(3, solution.cycleLength(longerCycle));
  }

  @Test
  void templateMethodsRemainUnimplemented() {
    CycleDetection template = new CycleDetection();

    assertThrows(UnsupportedOperationException.class, () -> template.hasCycle(null));
    assertThrows(UnsupportedOperationException.class, () -> template.detectCycleStart(null));
    assertThrows(UnsupportedOperationException.class, () -> template.cycleLength(null));
  }
}
