public class InternalService {
  private final RateLimiter limiter;

  public InternalService(RateLimiter limiter) {
    this.limiter = limiter;
  }

  public void processTask(String tenant, boolean needsExternal, String data, int time) {
    System.out.println("> Processing task for: " + tenant);

    if (!needsExternal) {
      System.out.println("Local processing only. Skipping rate limit.");
      return;
    }

    if (limiter.isAllowed("tenant:" + tenant, time)) {
      System.out.println("Permitted. Calling external API...");
      executeExternalCall(data);
    } else {
      System.out.println("Throttled. External resource limit reached.");
    }
  }

  private void executeExternalCall(String data) {
    System.out.println("API Request sent with data: " + data);
  }
}