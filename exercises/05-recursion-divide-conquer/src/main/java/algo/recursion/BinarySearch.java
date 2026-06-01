package algo.recursion;

import java.util.Objects;

/** Binary-search based solutions for common array search problems. */
public final class BinarySearch {

  private BinarySearch() {}

  /**
   * Returns the index where the target exists or should be inserted to keep the array sorted.
   *
   * @param values sorted values
   * @param target target to locate
   * @return existing index or insertion point
   */
  public static int searchInsert(int[] values, int target) {
    Objects.requireNonNull(values, "values must not be null");
    int left = 0;
    int right = values.length;
    while (left < right) {
      int mid = left + (right - left) / 2;
      if (values[mid] < target) {
        left = mid + 1;
      } else {
        right = mid;
      }
    }
    return left;
  }

  /**
   * Returns the first and last index of the target in a sorted array.
   *
   * @param values sorted values
   * @param target target to locate
   * @return two-element array containing first and last index, or {@code [-1, -1]}
   */
  public static int[] searchRange(int[] values, int target) {
    Objects.requireNonNull(values, "values must not be null");
    int first = firstGreaterOrEqual(values, target);
    if (first == values.length || values[first] != target) {
      return new int[] {-1, -1};
    }
    int last = firstGreaterThan(values, target) - 1;
    return new int[] {first, last};
  }

  /**
   * Finds the median of two sorted arrays in logarithmic time.
   *
   * @param first first sorted array
   * @param second second sorted array
   * @return median value
   */
  public static double findMedianSortedArrays(int[] first, int[] second) {
    Objects.requireNonNull(first, "first must not be null");
    Objects.requireNonNull(second, "second must not be null");
    if (first.length > second.length) {
      return findMedianSortedArrays(second, first);
    }
    if (first.length == 0 && second.length == 0) {
      throw new IllegalArgumentException("At least one array must contain values");
    }

    int totalLeft = (first.length + second.length + 1) / 2;
    int left = 0;
    int right = first.length;
    while (left <= right) {
      int partitionFirst = left + (right - left) / 2;
      int partitionSecond = totalLeft - partitionFirst;

      int maxLeftFirst = partitionFirst == 0 ? Integer.MIN_VALUE : first[partitionFirst - 1];
      int minRightFirst =
          partitionFirst == first.length ? Integer.MAX_VALUE : first[partitionFirst];
      int maxLeftSecond = partitionSecond == 0 ? Integer.MIN_VALUE : second[partitionSecond - 1];
      int minRightSecond =
          partitionSecond == second.length ? Integer.MAX_VALUE : second[partitionSecond];

      if (maxLeftFirst <= minRightSecond && maxLeftSecond <= minRightFirst) {
        if (((first.length + second.length) & 1) == 1) {
          return Math.max(maxLeftFirst, maxLeftSecond);
        }
        return (Math.max(maxLeftFirst, maxLeftSecond) + Math.min(minRightFirst, minRightSecond))
            / 2.0;
      }
      if (maxLeftFirst > minRightSecond) {
        right = partitionFirst - 1;
      } else {
        left = partitionFirst + 1;
      }
    }
    throw new IllegalStateException("Unable to compute median for the provided arrays");
  }

  /**
   * Searches for a target in a rotated sorted array of distinct values.
   *
   * @param values rotated sorted values
   * @param target target to locate
   * @return target index, or {@code -1} when absent
   */
  public static int searchRotatedArray(int[] values, int target) {
    Objects.requireNonNull(values, "values must not be null");
    int left = 0;
    int right = values.length - 1;
    while (left <= right) {
      int mid = left + (right - left) / 2;
      if (values[mid] == target) {
        return mid;
      }
      if (values[left] <= values[mid]) {
        if (values[left] <= target && target < values[mid]) {
          right = mid - 1;
        } else {
          left = mid + 1;
        }
      } else {
        if (values[mid] < target && target <= values[right]) {
          left = mid + 1;
        } else {
          right = mid - 1;
        }
      }
    }
    return -1;
  }

  /**
   * Returns the minimum value in a rotated sorted array of distinct values.
   *
   * @param values rotated sorted values
   * @return minimum element
   */
  public static int minInRotatedArray(int[] values) {
    Objects.requireNonNull(values, "values must not be null");
    if (values.length == 0) {
      throw new IllegalArgumentException("values must not be empty");
    }
    int left = 0;
    int right = values.length - 1;
    while (left < right) {
      int mid = left + (right - left) / 2;
      if (values[mid] > values[right]) {
        left = mid + 1;
      } else {
        right = mid;
      }
    }
    return values[left];
  }

  private static int firstGreaterOrEqual(int[] values, int target) {
    int left = 0;
    int right = values.length;
    while (left < right) {
      int mid = left + (right - left) / 2;
      if (values[mid] < target) {
        left = mid + 1;
      } else {
        right = mid;
      }
    }
    return left;
  }

  private static int firstGreaterThan(int[] values, int target) {
    int left = 0;
    int right = values.length;
    while (left < right) {
      int mid = left + (right - left) / 2;
      if (values[mid] <= target) {
        left = mid + 1;
      } else {
        right = mid;
      }
    }
    return left;
  }

  /** Template API for binary-search exercises. */
  public static final class Template {
    public int searchInsert(int[] nums, int target) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int[] searchRange(int[] nums, int target) {
      throw new UnsupportedOperationException("実装してください");
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int searchRotatedArray(int[] nums, int target) {
      throw new UnsupportedOperationException("実装してください");
    }

    public int minInRotatedArray(int[] nums) {
      throw new UnsupportedOperationException("実装してください");
    }
  }
}
