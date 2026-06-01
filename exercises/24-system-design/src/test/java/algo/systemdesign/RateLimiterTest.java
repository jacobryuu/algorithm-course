package algo.systemdesign;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RateLimiterTest {
  @Test
  void tokenBucketRespectsCapacityAndRefill() {
    MutableClock clock = new MutableClock();
    RateLimiter.TokenBucket bucket = new RateLimiter.TokenBucket(2, 1.0, clock);
    assertTrue(bucket.isAllowed("alice"));
    assertTrue(bucket.isAllowed("alice"));
    assertFalse(bucket.isAllowed("alice"));
    clock.advance(1000);
    assertTrue(bucket.isAllowed("alice"));
  }

  @Test
  void slidingWindowTracksRecentRequests() {
    MutableClock clock = new MutableClock();
    RateLimiter.SlidingWindowCounter limiter = new RateLimiter.SlidingWindowCounter(2, 1000, clock);
    assertTrue(limiter.isAllowed("bob"));
    assertTrue(limiter.isAllowed("bob"));
    assertFalse(limiter.isAllowed("bob"));
    clock.advance(1001);
    assertTrue(limiter.isAllowed("bob"));
  }

  private static final class MutableClock implements RateLimiter.Clock {
    private long now;

    @Override
    public long nowMillis() {
      return now;
    }

    private void advance(long deltaMillis) {
      now += deltaMillis;
    }
  }
}
