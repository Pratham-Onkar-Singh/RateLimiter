import java.util.ArrayList;
import java.util.List;

public class RateLimiter {
  private final RateLimiterAlgorithm strategy;
  private final List<RateLimitRule> configRules;

  public RateLimiter(RateLimiterAlgorithm strategy, List<RateLimitRule> configRules) {
    this.strategy = strategy;
    this.configRules = new ArrayList<>(configRules);
  }

  public boolean isAllowed(String userKey, int timestamp) {
    return strategy.isAllowed(userKey, configRules, timestamp);
  }
}