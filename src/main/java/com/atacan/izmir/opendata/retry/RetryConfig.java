package com.atacan.izmir.opendata.retry;

import java.util.Set;

/** Immutable configuration for exponential backoff HTTP retries. */
public record RetryConfig(
    int maxRetries,
    long baseDelayMs,
    long maxDelayMs,
    Set<Integer> retryStatusCodes,
    boolean jitter,
    long maxRetryAfterMs) {

  public static final Set<Integer> DEFAULT_STATUS_CODES = Set.of(408, 429, 500, 502, 503, 504);

  public static RetryConfig defaults() {
    return new RetryConfig(3, 300L, 3000L, DEFAULT_STATUS_CODES, true, 60_000L);
  }

  public static RetryConfig disabled() {
    return new RetryConfig(0, 0L, 0L, Set.of(), false, 0L);
  }
}
