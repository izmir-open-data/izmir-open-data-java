package com.atacan.izmir.opendata.monitoring;

/** Health check result for a single upstream endpoint probe. */
public record ProbeResult(
    String name,
    HealthStatus status,
    long latencyMs,
    Integer recordCount,
    String errorMessage) {}
