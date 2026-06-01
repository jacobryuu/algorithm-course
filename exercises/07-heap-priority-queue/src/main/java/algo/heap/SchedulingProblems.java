package algo.heap;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.PriorityQueue;

/** Priority-queue solutions for scheduling and interval overlap problems. */
public class SchedulingProblems {
  /**
   * Returns the minimum number of meeting rooms required to schedule all intervals.
   *
   * @param intervals meeting intervals as {@code [start, end]}
   * @return minimum number of rooms needed
   */
  public int minMeetingRooms(int[][] intervals) {
    Objects.requireNonNull(intervals, "intervals must not be null");
    if (intervals.length == 0) {
      return 0;
    }

    int[][] sorted =
        Arrays.stream(intervals)
            .map(interval -> Arrays.copyOf(interval, interval.length))
            .toArray(int[][]::new);
    Arrays.sort(sorted, Comparator.comparingInt(interval -> interval[0]));

    PriorityQueue<Integer> endTimes = new PriorityQueue<>();
    int maxRooms = 0;
    for (int[] interval : sorted) {
      while (!endTimes.isEmpty() && endTimes.peek() <= interval[0]) {
        endTimes.poll();
      }
      endTimes.offer(interval[1]);
      maxRooms = Math.max(maxRooms, endTimes.size());
    }
    return maxRooms;
  }

  /**
   * Returns the least intervals required to execute all tasks with cooldown {@code n}.
   *
   * @param tasks tasks identified by letters
   * @param n cooldown between identical tasks
   * @return minimum schedule length
   */
  public int taskScheduler(char[] tasks, int n) {
    Objects.requireNonNull(tasks, "tasks must not be null");
    if (tasks.length == 0) {
      return 0;
    }

    int[] counts = new int[26];
    int maxFrequency = 0;
    for (char task : tasks) {
      counts[task - 'A']++;
      maxFrequency = Math.max(maxFrequency, counts[task - 'A']);
    }

    int tasksWithMaxFrequency = 0;
    for (int count : counts) {
      if (count == maxFrequency) {
        tasksWithMaxFrequency++;
      }
    }

    int frame = (maxFrequency - 1) * (n + 1) + tasksWithMaxFrequency;
    return Math.max(tasks.length, frame);
  }

  /**
   * Interprets the input as inclusive intervals {@code [start, end]}. Returns the number of active
   * overlapping intervals after each interval start is processed, with intervals processed in
   * ascending start-time order.
   *
   * @param intervals intervals as {@code [start, end]}
   * @return overlap counts aligned to sorted-by-start processing order
   */
  public int[] iplocation(int[][] intervals) {
    Objects.requireNonNull(intervals, "intervals must not be null");
    if (intervals.length == 0) {
      return new int[0];
    }

    int[][] sorted =
        Arrays.stream(intervals)
            .map(interval -> Arrays.copyOf(interval, interval.length))
            .toArray(int[][]::new);
    Arrays.sort(
        sorted,
        Comparator.comparingInt((int[] interval) -> interval[0])
            .thenComparingInt(interval -> interval[1]));

    PriorityQueue<Integer> activeEnds = new PriorityQueue<>();
    int[] overlaps = new int[sorted.length];
    for (int i = 0; i < sorted.length; i++) {
      int start = sorted[i][0];
      while (!activeEnds.isEmpty() && activeEnds.peek() < start) {
        activeEnds.poll();
      }
      activeEnds.offer(sorted[i][1]);
      overlaps[i] = activeEnds.size();
    }
    return overlaps;
  }

  /** Template API for scheduling and overlap exercises. */
  public static class Template {
    public int minMeetingRooms(int[][] intervals) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int taskScheduler(char[] tasks, int n) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[] iplocation(int[][] intervals) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
