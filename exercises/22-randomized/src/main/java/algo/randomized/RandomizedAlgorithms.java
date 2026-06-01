package algo.randomized;

import java.util.Arrays;
import java.util.Random;

public class RandomizedAlgorithms {
  private final Random random = new Random(42);

  public int[] randomizedQuickSort(int[] arr) {
    int[] copy = Arrays.copyOf(arr, arr.length);
    quickSort(copy, 0, copy.length - 1);
    return copy;
  }

  public int randomizedSelect(int[] arr, int k) {
    if (k < 0 || k >= arr.length) {
      throw new IllegalArgumentException("k out of bounds");
    }
    int[] copy = Arrays.copyOf(arr, arr.length);
    return quickSelect(copy, 0, copy.length - 1, k);
  }

  public int[] reservoirSampling(int[] stream, int k) {
    if (k <= 0) {
      return new int[0];
    }
    int sampleSize = Math.min(k, stream.length);
    int[] sample = Arrays.copyOf(stream, sampleSize);
    for (int i = sampleSize; i < stream.length; i++) {
      int index = random.nextInt(i + 1);
      if (index < sampleSize) {
        sample[index] = stream[i];
      }
    }
    return sample;
  }

  private void quickSort(int[] arr, int left, int right) {
    if (left >= right) {
      return;
    }
    int pivot = partition(arr, left, right);
    quickSort(arr, left, pivot - 1);
    quickSort(arr, pivot + 1, right);
  }

  private int quickSelect(int[] arr, int left, int right, int k) {
    if (left == right) {
      return arr[left];
    }
    int pivot = partition(arr, left, right);
    if (pivot == k) {
      return arr[pivot];
    }
    return pivot > k ? quickSelect(arr, left, pivot - 1, k) : quickSelect(arr, pivot + 1, right, k);
  }

  private int partition(int[] arr, int left, int right) {
    int pivotIndex = left + random.nextInt(right - left + 1);
    swap(arr, pivotIndex, right);
    int pivot = arr[right];
    int store = left;
    for (int i = left; i < right; i++) {
      if (arr[i] <= pivot) {
        swap(arr, store++, i);
      }
    }
    swap(arr, store, right);
    return store;
  }

  private void swap(int[] arr, int i, int j) {
    int tmp = arr[i];
    arr[i] = arr[j];
    arr[j] = tmp;
  }
}
