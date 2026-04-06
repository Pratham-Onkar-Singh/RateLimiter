import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<RateLimitRule> myRules = List.of(
        new RateLimitRule("Standard", 3, 60),
        new RateLimitRule("Burst", 10, 3600));

    executeDemo("Fixed Window Implementation", new FixedWindowAlgorithm(), myRules);
    System.out.println("-------------------------------------------");
    executeDemo("Sliding Window Implementation", new SlidingWindowAlgorithm(), myRules);
  }

  private static void executeDemo(String label, RateLimiterAlgorithm algo, List<RateLimitRule> rules) {
    System.out.println("Starting Demo: " + label);
    RateLimiter limiter = new RateLimiter(algo, rules);
    InternalService service = new InternalService(limiter);
    boolean[] externalRequirements = { true, true, false, true, true, true };
    int clock = 0;

    for (int i = 0; i < externalRequirements.length; i++) {
      service.processTask("T-ALPHA", externalRequirements[i], "payload-" + i, clock);
      clock += 15;
    }
  }
}