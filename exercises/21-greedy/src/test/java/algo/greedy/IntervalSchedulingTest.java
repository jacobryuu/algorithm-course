package algo.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class IntervalSchedulingTest {
  private final IntervalScheduling scheduling = new IntervalScheduling();

  @Test
  void solvesIntervalProblems() {
    int[][] intervals = {{1, 3}, {2, 4}, {3, 5}, {7, 8}};
    assertEquals(3, scheduling.maxNonOverlappingIntervals(intervals));
    assertEquals(1, scheduling.minIntervalsToRemove(intervals));
    assertArrayEquals(new int[] {1, 5, 7, 8}, scheduling.mergeIntervals(intervals));
  }

  @Test
  void assignsMeetingsUsingMinimumRooms() {
    int[] rooms = scheduling.meetingSchedule(new int[][] {{0, 30}, {5, 10}, {15, 20}});
    int maxRoom = Math.max(rooms[0], Math.max(rooms[1], rooms[2]));
    assertEquals(1, maxRoom);
  }
}
