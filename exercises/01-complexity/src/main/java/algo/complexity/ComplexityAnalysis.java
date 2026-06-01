package algo.complexity;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Complexity analysis exercises / 計算量解析の演習です。
 *
 * <p>Problems / 問題:
 *
 * <ul>
 *   <li>sumOfDivisors: compute the sum of all positive divisors of {@code n} in {@code O(sqrt(n))}.
 *   <li>fibonacci: compute {@code F(n)} with matrix exponentiation in {@code O(log n)}.
 *   <li>twoSum: find two indices whose values add up to {@code target} in {@code O(n)}.
 *   <li>isPrime: test primality for a signed {@code long} using deterministic Miller-Rabin.
 * </ul>
 *
 * <p>Examples / 例:
 *
 * <pre>
 * sumOfDivisors(12) = 28
 * fibonacci(10) = 55
 * twoSum([2, 7, 11, 15], 9) = [0, 1]
 * isPrime(97) = true
 * </pre>
 */
public class ComplexityAnalysis {

  /**
   * Returns the sum of all positive divisors of {@code n}.
   *
   * @param n positive integer / 正の整数
   * @return sum of divisors / 約数の総和
   */
  public long sumOfDivisors(long n) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Returns the n-th Fibonacci number with {@code F(0)=0, F(1)=1}.
   *
   * @param n index / 添字
   * @return Fibonacci number / フィボナッチ数
   */
  public long fibonacci(long n) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Finds two indices {@code i < j} such that {@code nums[i] + nums[j] = target}.
   *
   * @param nums input array / 入力配列
   * @param target desired sum / 目標和
   * @return indices, or {@code [-1, -1]} when no pair exists / 添字の組、見つからなければ {@code [-1, -1]}
   */
  public int[] twoSum(int[] nums, int target) {
    throw new UnsupportedOperationException("実装してください");
  }

  /**
   * Returns whether {@code n} is prime.
   *
   * @param n value to test / 判定する値
   * @return {@code true} if prime / 素数なら {@code true}
   */
  public boolean isPrime(long n) {
    throw new UnsupportedOperationException("実装してください");
  }

  /** Working reference implementation / 動作する参照実装。 */
  public static class Solution extends ComplexityAnalysis {
    private static final long[] MILLER_RABIN_BASES = {
      2L, 325L, 9_375L, 28_178L, 450_775L, 9_780_504L, 1_795_265_022L
    };
    private static final long[] SMALL_PRIMES = {
      2L, 3L, 5L, 7L, 11L, 13L, 17L, 19L, 23L, 29L, 31L, 37L
    };

    @Override
    public int sumOfDivisors(int n) {
      return Math.toIntExact(sumOfDivisors((long) n));
    }

    @Override
    public long sumOfDivisors(long n) {
      if (n <= 0) {
        throw new IllegalArgumentException("n must be positive");
      }
      long sum = 0;
      for (long divisor = 1; divisor <= n / divisor; divisor++) {
        if (n % divisor == 0) {
          long pair = n / divisor;
          sum += divisor;
          if (pair != divisor) {
            sum += pair;
          }
        }
      }
      return sum;
    }

    @Override
    public long fibonacci(int n) {
      return fibonacci((long) n);
    }

    @Override
    public long fibonacci(long n) {
      if (n < 0 || n > 92) {
        throw new IllegalArgumentException("n must be between 0 and 92 inclusive");
      }
      long[][] result = {{1, 0}, {0, 1}};
      long[][] base = {{1, 1}, {1, 0}};
      long exponent = n;
      while (exponent > 0) {
        if ((exponent & 1L) == 1L) {
          result = multiply2x2(result, base);
        }
        base = multiply2x2(base, base);
        exponent >>= 1;
      }
      return result[0][1];
    }

    @Override
    public int[] twoSum(int[] nums, int target) {
      Objects.requireNonNull(nums, "nums must not be null");
      Map<Integer, Integer> firstIndex = new HashMap<>();
      for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        Integer other = firstIndex.get(complement);
        if (other != null) {
          return new int[] {other, i};
        }
        firstIndex.putIfAbsent(nums[i], i);
      }
      return new int[] {-1, -1};
    }

    @Override
    public boolean isPrime(long n) {
      if (n < 2) {
        return false;
      }
      for (long prime : SMALL_PRIMES) {
        if (n == prime) {
          return true;
        }
        if (n % prime == 0) {
          return false;
        }
      }

      long d = n - 1;
      int s = 0;
      while ((d & 1L) == 0L) {
        d >>= 1;
        s++;
      }

      BigInteger bigN = BigInteger.valueOf(n);
      BigInteger nMinusOne = bigN.subtract(BigInteger.ONE);
      BigInteger bigD = BigInteger.valueOf(d);
      for (long base : MILLER_RABIN_BASES) {
        long a = base % n;
        if (a == 0) {
          continue;
        }
        BigInteger x = BigInteger.valueOf(a).modPow(bigD, bigN);
        if (x.equals(BigInteger.ONE) || x.equals(nMinusOne)) {
          continue;
        }
        boolean composite = true;
        for (int r = 1; r < s; r++) {
          x = x.multiply(x).mod(bigN);
          if (x.equals(nMinusOne)) {
            composite = false;
            break;
          }
        }
        if (composite) {
          return false;
        }
      }
      return true;
    }

    private long[][] multiply2x2(long[][] left, long[][] right) {
      return new long[][] {
        {
          left[0][0] * right[0][0] + left[0][1] * right[1][0],
          left[0][0] * right[0][1] + left[0][1] * right[1][1]
        },
        {
          left[1][0] * right[0][0] + left[1][1] * right[1][0],
          left[1][0] * right[0][1] + left[1][1] * right[1][1]
        }
      };
    }
  }

  public int sumOfDivisors(int n) {
    return Math.toIntExact(sumOfDivisors((long) n));
  }

  public long fibonacci(int n) {
    return fibonacci((long) n);
  }
}
