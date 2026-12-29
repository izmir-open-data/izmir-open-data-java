package com.atacan.izmir.opendata.monitoring;

import com.atacan.izmir.opendata.IzmirDataClient;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/** Runs availability and latency probes against Izmir Open Data upstream services. */
public class HealthChecker {

  public static final long DEFAULT_SLOW_THRESHOLD_MS = 5000L;

  private final IzmirDataClient client;
  private final long slowThresholdMs;

  public HealthChecker(IzmirDataClient client) {
    this(client, DEFAULT_SLOW_THRESHOLD_MS);
  }

  public HealthChecker(IzmirDataClient client, long slowThresholdMs) {
    this.client = client;
    this.slowThresholdMs = slowThresholdMs > 0 ? slowThresholdMs : DEFAULT_SLOW_THRESHOLD_MS;
  }

  public HealthReport checkAll() {
    List<ProbeResult> results = new ArrayList<>();
    results.add(
        runProbe("eczaneler.getNobetciList", () -> client.eczaneler().getNobetciList().size()));
    results.add(runProbe("ckan.listPackages", () -> client.ckan().listPackages(5, 0).size()));

    int healthy = 0;
    int degraded = 0;
    int unhealthy = 0;
    for (ProbeResult r : results) {
      switch (r.status()) {
        case HEALTHY -> healthy++;
        case DEGRADED -> degraded++;
        case UNHEALTHY -> unhealthy++;
      }
    }

    HealthStatus overall = HealthStatus.HEALTHY;
    if (unhealthy > 0 && healthy == 0 && degraded == 0) {
      overall = HealthStatus.UNHEALTHY;
    } else if (unhealthy > 0 || degraded > 0) {
      overall = HealthStatus.DEGRADED;
    }

    return new HealthReport(
        Instant.now(), overall, results.size(), healthy, degraded, unhealthy, List.copyOf(results));
  }

  public ProbeResult runProbe(String name, Supplier<Integer> countSupplier) {
    long start = System.currentTimeMillis();
    try {
      Integer count = countSupplier.get();
      long latency = System.currentTimeMillis() - start;
      HealthStatus status =
          latency > slowThresholdMs ? HealthStatus.DEGRADED : HealthStatus.HEALTHY;
      return new ProbeResult(name, status, latency, count, null);
    } catch (Exception e) {
      long latency = System.currentTimeMillis() - start;
      return new ProbeResult(name, HealthStatus.UNHEALTHY, latency, null, e.getMessage());
    }
  }
}
