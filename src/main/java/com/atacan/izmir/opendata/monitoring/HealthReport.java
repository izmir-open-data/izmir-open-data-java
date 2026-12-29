package com.atacan.izmir.opendata.monitoring;

import java.time.Instant;
import java.util.List;

/** Aggregate health check report across municipal API probes. */
public record HealthReport(
    Instant checkedAt,
    HealthStatus overallStatus,
    int totalProbes,
    int healthy,
    int degraded,
    int unhealthy,
    List<ProbeResult> results) {}
