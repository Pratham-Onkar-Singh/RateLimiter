public class RateLimitRule {
  private final String ruleName;
  private final int limit;
  private final int durationSeconds;

  public RateLimitRule(String ruleName, int limit, int durationSeconds) {
    this.ruleName = ruleName;
    this.limit = limit;
    this.durationSeconds = durationSeconds;
  }

  public String getName() {
    return ruleName;
  }

  public int getMaxRequests() {
    return limit;
  }

  public int getWindowSize() {
    return durationSeconds;
  }
}