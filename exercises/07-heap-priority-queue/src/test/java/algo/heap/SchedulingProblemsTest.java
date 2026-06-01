package algo.heap;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulingProblemsTest {
  private final SchedulingProblems problems = new SchedulingProblems();

  @Test
  void minMeetingRoomsCountsMaximumConcurrentMeetings() {
    assertEquals(2, problems.minMeetingRooms(new int[][] {{0, 30}, {5, 10}, {15, 20}}));
    assertEquals(1, problems.minMeetingRooms(new int[][] {{7, 10}, {10, 12}}));
  }

  @Test
  void taskSchedulerComputesMinimumScheduleLength() {
    assertEquals(8, problems.taskScheduler(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 2));
    assertEquals(6, problems.taskScheduler(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 0));
  }

  @Test
  void iplocationReturnsOverlapCountsInSortedStartOrder() {
    int[] overlaps = problems.iplocation(new int[][] {{2, 6}, {8, 9}, {1, 4}, {4, 7}});

    assertArrayEquals(new int[] {1, 2, 3, 1}, overlaps);
  }

  @Test
  void emptyInputsProduceEmptyOrZeroResults() {
    assertEquals(0, problems.minMeetingRooms(new int[0][0]));
    assertEquals(0, problems.taskScheduler(new char[0], 3));
    assertArrayEquals(new int[0], problems.iplocation(new int[0][0]));
  }
}
