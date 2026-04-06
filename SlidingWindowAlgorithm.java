import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowAlgorithm implements RateLimiterAlgorithm {
  private final ConcurrentHashMap<String, Statistics> statsMap = new ConcurrentHashMap<>();

  @Override
  public boolean isAllowed(String key, List<RateLimitRule> rules, int currentTime) {
    synchronized (key.intern()) {
      for (RateLimitRule rule : rules) {
        Statistics stats = statsMap.computeIfAbsent(key + ":" + rule.getName(), k -> new Statistics());
        int interval = rule.getWindowSize();
        int windowFloor = (currentTime / interval) * interval;

        if (stats.lastWindowStart != windowFloor) {
          stats.prevCount = (stats.lastWindowStart + interval == windowFloor) ? stats.currCount : 0;
          stats.lastWindowStart = windowFloor;
          stats.currCount = 0;
        }

        double weight = (double) (interval - (currentTime % interval)) / interval;
        if (stats.currCount + (stats.prevCount * weight) >= rule.getMaxRequests()) {
          return false;
        }
      }

      for (RateLimitRule rule : rules) {
        statsMap.get(key + ":" + rule.getName()).currCount++;
      }
      return true;
    }
  }

  private static class Statistics {
    int lastWindowStart = -1;
    int prevCount = 0;
    int currCount = 0;
  }
}