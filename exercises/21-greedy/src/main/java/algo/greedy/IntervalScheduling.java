package algo.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class IntervalScheduling {
  public int maxNonOverlappingIntervals(int[][] intervals) {
    int[][] copy = copy(intervals);
    Arrays.sort(copy, Comparator.comparingInt(a -> a[1]));
    int count = 0;
    int end = Integer.MIN_VALUE;
    for (int[] interval : copy) {
      if (interval[0] >= end) {
        count++;
        end = interval[1];
      }
    }
    return count;
  }

  public int minIntervalsToRemove(int[][] intervals) {
    return intervals.length - maxNonOverlappingIntervals(intervals);
  }

  public int[] mergeIntervals(int[][] intervals) {
    if (intervals.length == 0) {
      return new int[0];
    }
    int[][] copy = copy(intervals);
    Arrays.sort(copy, Comparator.comparingInt(a -> a[0]));
    List<int[]> merged = new ArrayList<>();
    int[] current = Arrays.copyOf(copy[0], 2);
    for (int i = 1; i < copy.length; i++) {
      if (copy[i][0] <= current[1]) {
        current[1] = Math.max(current[1], copy[i][1]);
      } else {
        merged.add(current);
        current = Arrays.copyOf(copy[i], 2);
      }
    }
    merged.add(current);
    int[] flattened = new int[merged.size() * 2];
    int index = 0;
    for (int[] interval : merged) {
      flattened[index++] = interval[0];
      flattened[index++] = interval[1];
    }
    return flattened;
  }

  public int[] meetingSchedule(int[][] intervals) {
    int n = intervals.length;
    int[][] meetings = new int[n][3];
    for (int i = 0; i < n; i++) {
      meetings[i] = new int[] {intervals[i][0], intervals[i][1], i};
    }
    Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));
    PriorityQueue<int[]> busy = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
    PriorityQueue<Integer> available = new PriorityQueue<>();
    int nextRoom = 0;
    int[] assignment = new int[n];
    for (int[] meeting : meetings) {
      while (!busy.isEmpty() && busy.peek()[0] <= meeting[0]) {
        available.offer(busy.poll()[1]);
      }
      int room = available.isEmpty() ? nextRoom++ : available.poll();
      assignment[meeting[2]] = room;
      busy.offer(new int[] {meeting[1], room});
    }
    return assignment;
  }

  private int[][] copy(int[][] intervals) {
    int[][] copy = new int[intervals.length][];
    for (int i = 0; i < intervals.length; i++) {
      copy[i] = Arrays.copyOf(intervals[i], 2);
    }
    return copy;
  }
}
