package algo.bitmaskdp;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Digit-DP style counting and generation exercises. */
public class DigitDP {

  /**
   * Counts all non-negative integers less than {@code 10^n} whose digits are unique.
   *
   * @param n number of digits available
   * @return count of integers with no repeated digits
   */
  public int countNumbersWithUniqueDigits(int n) {
    if (n == 0) {
      return 1;
    }
    int answer = 10;
    int unique = 9;
    int available = 9;
    for (int len = 2; len <= n && available > 0; len++) {
      unique *= available;
      answer += unique;
      available--;
    }
    return answer;
  }

  /**
   * Counts how many positive integers less than or equal to {@code n} can be formed using a digit
   * set.
   *
   * <p>Digits may be reused arbitrarily.
   *
   * @param digits allowed digits as strings, e.g. {@code ["1", "3", "5"]}
   * @param n upper bound
   * @return count of representable integers in {@code [1, n]}
   */
  public int atMostNGivenDigitSet(String[] digits, int n) {
    char[] limit = String.valueOf(n).toCharArray();
    int m = limit.length;
    int d = digits.length;
    int answer = 0;
    for (int len = 1; len < m; len++) {
      answer += (int) Math.pow(d, len);
    }
    for (int i = 0; i < m; i++) {
      boolean matched = false;
      for (String digit : digits) {
        char ch = digit.charAt(0);
        if (ch < limit[i]) {
          answer += (int) Math.pow(d, m - i - 1);
        } else if (ch == limit[i]) {
          matched = true;
        }
      }
      if (!matched) {
        return answer;
      }
    }
    return answer + 1;
  }

  /**
   * Generates all stepping numbers within an inclusive range.
   *
   * <p>A stepping number has adjacent digits differing by exactly one. The returned array is sorted
   * in ascending order.
   *
   * @param low lower bound
   * @param high upper bound
   * @return sorted stepping numbers in the range
   */
  public int[] countSteppingNumbers(int low, int high) {
    List<Integer> result = new ArrayList<>();
    if (low == 0) {
      result.add(0);
    }
    ArrayDeque<Long> queue = new ArrayDeque<>();
    for (long digit = 1; digit <= 9; digit++) {
      queue.offer(digit);
    }
    while (!queue.isEmpty()) {
      long value = queue.poll();
      if (value > high) {
        continue;
      }
      if (value >= low) {
        result.add((int) value);
      }
      long last = value % 10;
      if (value <= high / 10) {
        if (last > 0) {
          queue.offer(value * 10 + (last - 1));
        }
        if (last < 9) {
          queue.offer(value * 10 + (last + 1));
        }
      }
    }
    result.sort(Integer::compareTo);
    return result.stream().mapToInt(Integer::intValue).toArray();
  }
}
