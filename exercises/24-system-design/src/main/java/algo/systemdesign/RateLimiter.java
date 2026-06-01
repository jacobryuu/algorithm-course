package algo.systemdesign;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public final class RateLimiter {
  private RateLimiter() {}

  public interface Clock {
    long nowMillis();
  }

  public static class TokenBucket {
    private final long capacity;
    private final double refillPerSecond;
    private final Clock clock;
    private final Map<String, BucketState> state = new HashMap<>();

    public TokenBucket(long capacity, double refillPerSecond) {
      this(capacity, refillPerSecond, System::currentTimeMillis);
    }

    public TokenBucket(long capacity, double refillPerSecond, Clock clock) {
      this.capacity = capacity;
      this.refillPerSecond = refillPerSecond;
      this.clock = clock;
    }

    public boolean isAllowed(String userId) {
      long now = clock.nowMillis();
      BucketState bucket = state.computeIfAbsent(userId, ignored -> new BucketState(capacity, now));
      double replenished = (now - bucket.timestamp) * refillPerSecond / 1000.0;
      bucket.tokens = Math.min(capacity, bucket.tokens + replenished);
      bucket.timestamp = now;
      if (bucket.tokens < 1.0) {
        return false;
      }
      bucket.tokens -= 1.0;
      return true;
    }

    private static final class BucketState {
      private double tokens;
      private long timestamp;

      private BucketState(double tokens, long timestamp) {
        this.tokens = tokens;
        this.timestamp = timestamp;
      }
    }
  }

  public static class SlidingWindowCounter {
    private final int limit;
    private final long windowMillis;
    private final Clock clock;
    private final Map<String, ArrayDeque<Long>> requests = new HashMap<>();

    public SlidingWindowCounter(int limit, long windowMillis) {
      this(limit, windowMillis, System::currentTimeMillis);
    }

    public SlidingWindowCounter(int limit, long windowMillis, Clock clock) {
      this.limit = limit;
      this.windowMillis = windowMillis;
      this.clock = clock;
    }

    public boolean isAllowed(String userId) {
      long now = clock.nowMillis();
      ArrayDeque<Long> queue = requests.computeIfAbsent(userId, ignored -> new ArrayDeque<>());
      while (!queue.isEmpty() && queue.peekFirst() <= now - windowMillis) {
        queue.pollFirst();
      }
      if (queue.size() >= limit) {
        return false;
      }
      queue.addLast(now);
      return true;
    }
  }
}
