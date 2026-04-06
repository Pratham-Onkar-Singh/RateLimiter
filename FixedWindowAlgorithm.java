import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowAlgorithm implements RateLimiterAlgorithm {
  private final Map<String, Counter> tracker = new ConcurrentHashMap<>();

  @Override
  public boolean isAllowed(String key, List<RateLimitRule> rules, int currentTime) {
    synchronized (key.intern()) {
      for (RateLimitRule rule : rules) {
        String entryKey = key + ":" + rule.getName();
        Counter counter = tracker.computeIfAbsent(entryKey, k -> new Counter());

        int windowId = currentTime / rule.getWindowSize();
        if (counter.currentWindow != windowId) {
          counter.currentWindow = windowId;
          counter.count = 0;
        }

        if (counter.count >= rule.getMaxRequests()) {
          return false;
        }
      }
      
      for (RateLimitRule rule : rules) {
        tracker.get(key + ":" + rule.getName()).count++;
      }
      return true;
    }
  }

  private static class Counter {
    int currentWindow = -1;
    int count = 0;
  }
}