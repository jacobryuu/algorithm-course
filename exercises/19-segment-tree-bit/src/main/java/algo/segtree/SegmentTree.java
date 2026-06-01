package algo.segtree;

public class SegmentTree {
  private final int n;
  private final long[] sum;
  private final int[] max;
  private final int[] lazy;

  public SegmentTree(int[] arr) {
    this.n = arr.length;
    this.sum = new long[Math.max(1, 4 * n)];
    this.max = new int[Math.max(1, 4 * n)];
    this.lazy = new int[Math.max(1, 4 * n)];
    if (n > 0) {
      build(1, 0, n - 1, arr);
    }
  }

  public void updateRange(int l, int r, int val) {
    if (n == 0 || l > r) {
      return;
    }
    updateRange(1, 0, n - 1, l, r, val);
  }

  public long queryRange(int l, int r) {
    if (n == 0 || l > r) {
      return 0;
    }
    return querySum(1, 0, n - 1, l, r);
  }

  public int queryMax(int l, int r) {
    if (n == 0 || l > r) {
      return Integer.MIN_VALUE;
    }
    return queryMax(1, 0, n - 1, l, r);
  }

  private void build(int node, int left, int right, int[] arr) {
    if (left == right) {
      sum[node] = arr[left];
      max[node] = arr[left];
      return;
    }
    int mid = (left + right) >>> 1;
    build(node * 2, left, mid, arr);
    build(node * 2 + 1, mid + 1, right, arr);
    pull(node);
  }

  private void updateRange(int node, int left, int right, int ql, int qr, int val) {
    if (ql <= left && right <= qr) {
      apply(node, left, right, val);
      return;
    }
    push(node, left, right);
    int mid = (left + right) >>> 1;
    if (ql <= mid) {
      updateRange(node * 2, left, mid, ql, qr, val);
    }
    if (qr > mid) {
      updateRange(node * 2 + 1, mid + 1, right, ql, qr, val);
    }
    pull(node);
  }

  private long querySum(int node, int left, int right, int ql, int qr) {
    if (ql <= left && right <= qr) {
      return sum[node];
    }
    push(node, left, right);
    int mid = (left + right) >>> 1;
    long result = 0;
    if (ql <= mid) {
      result += querySum(node * 2, left, mid, ql, qr);
    }
    if (qr > mid) {
      result += querySum(node * 2 + 1, mid + 1, right, ql, qr);
    }
    return result;
  }

  private int queryMax(int node, int left, int right, int ql, int qr) {
    if (ql <= left && right <= qr) {
      return max[node];
    }
    push(node, left, right);
    int mid = (left + right) >>> 1;
    int result = Integer.MIN_VALUE;
    if (ql <= mid) {
      result = Math.max(result, queryMax(node * 2, left, mid, ql, qr));
    }
    if (qr > mid) {
      result = Math.max(result, queryMax(node * 2 + 1, mid + 1, right, ql, qr));
    }
    return result;
  }

  private void apply(int node, int left, int right, int val) {
    sum[node] += (long) (right - left + 1) * val;
    max[node] += val;
    lazy[node] += val;
  }

  private void push(int node, int left, int right) {
    if (lazy[node] == 0 || left == right) {
      return;
    }
    int mid = (left + right) >>> 1;
    apply(node * 2, left, mid, lazy[node]);
    apply(node * 2 + 1, mid + 1, right, lazy[node]);
    lazy[node] = 0;
  }

  private void pull(int node) {
    sum[node] = sum[node * 2] + sum[node * 2 + 1];
    max[node] = Math.max(max[node * 2], max[node * 2 + 1]);
  }
}
