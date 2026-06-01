package algo.greedy;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class GreedyProblems {
  public boolean canJump(int[] nums) {
    int farthest = 0;
    for (int i = 0; i < nums.length; i++) {
      if (i > farthest) {
        return false;
      }
      farthest = Math.max(farthest, i + nums[i]);
    }
    return true;
  }

  public int minJumps(int[] nums) {
    if (nums.length < 2) {
      return 0;
    }
    int jumps = 0;
    int currentEnd = 0;
    int farthest = 0;
    for (int i = 0; i < nums.length - 1; i++) {
      farthest = Math.max(farthest, i + nums[i]);
      if (i == currentEnd) {
        jumps++;
        currentEnd = farthest;
      }
    }
    return jumps;
  }

  public int largestNumber(int[] nums) {
    String[] values = Arrays.stream(nums).mapToObj(String::valueOf).toArray(String[]::new);
    Arrays.sort(values, (a, b) -> (b + a).compareTo(a + b));
    if (values.length > 0 && values[0].equals("0")) {
      return 0;
    }
    BigInteger number = new BigInteger(String.join("", values));
    BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);
    return number.compareTo(maxInt) > 0 ? Integer.MAX_VALUE : number.intValue();
  }

  public int minRefuelStops(int target, int startFuel, int[][] stations) {
    PriorityQueue<Integer> fuel = new PriorityQueue<>(Collections.reverseOrder());
    int stops = 0;
    int index = 0;
    long reachable = startFuel;
    while (reachable < target) {
      while (index < stations.length && stations[index][0] <= reachable) {
        fuel.offer(stations[index++][1]);
      }
      if (fuel.isEmpty()) {
        return -1;
      }
      reachable += fuel.poll();
      stops++;
    }
    return stops;
  }
}
