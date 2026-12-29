package com.atacan.izmir.opendata.retry;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.concurrent.ThreadLocalRandom;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/** OkHttp interceptor implementing exponential backoff with jitter and Retry-After support. */
public class RetryInterceptor implements Interceptor {

  private final RetryConfig config;

  public RetryInterceptor(RetryConfig config) {
    this.config = config != null ? config : RetryConfig.defaults();
  }

  @Override
  public Response intercept(Chain chain) throws IOException {
    Request request = chain.request();
    int maxRetries = Math.max(0, Math.min(10, config.maxRetries()));
    IOException lastException = null;

    for (int attempt = 1; attempt <= maxRetries + 1; attempt++) {
      try {
        Response response = chain.proceed(request);
        if (attempt > maxRetries || !config.retryStatusCodes().contains(response.code())) {
          return response;
        }
        Long retryAfterMs = parseRetryAfterMs(response.header("Retry-After"));
        response.close();
        long delayMs =
            retryAfterMs != null
                ? Math.min(Math.max(0L, retryAfterMs), config.maxRetryAfterMs())
                : calculateBackoffMs(attempt);
        sleepQuietly(delayMs);
      } catch (IOException e) {
        lastException = e;
        if (attempt > maxRetries) {
          throw e;
        }
        sleepQuietly(calculateBackoffMs(attempt));
      }
    }

    throw lastException != null ? lastException : new IOException("Request failed after retries");
  }

  public long calculateBackoffMs(int attempt) {
    int safeAttempt = Math.max(1, Math.min(20, attempt));
    long base = Math.max(0L, config.baseDelayMs());
    long max = Math.max(base, config.maxDelayMs());
    long exponential = Math.min(max, base * (1L << (safeAttempt - 1)));
    if (!config.jitter() || exponential <= 0L) {
      return exponential;
    }
    return ThreadLocalRandom.current().nextLong(exponential + 1L);
  }

  public static Long parseRetryAfterMs(String headerValue) {
    if (headerValue == null || headerValue.isBlank()) {
      return null;
    }
    String trimmed = headerValue.trim();
    if (trimmed.matches("^\\d+$")) {
      try {
        return Long.parseLong(trimmed) * 1000L;
      } catch (NumberFormatException ignored) {
        return null;
      }
    }
    try {
      long targetMs =
          ZonedDateTime.parse(trimmed, DateTimeFormatter.RFC_1123_DATE_TIME)
              .toInstant()
              .toEpochMilli();
      return Math.max(0L, targetMs - System.currentTimeMillis());
    } catch (DateTimeParseException ignored) {
      return null;
    }
  }

  private void sleepQuietly(long delayMs) throws IOException {
    if (delayMs <= 0L) {
      return;
    }
    try {
      Thread.sleep(delayMs);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IOException("Retry interrupted", e);
    }
  }
}
