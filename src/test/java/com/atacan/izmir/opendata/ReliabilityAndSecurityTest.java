package com.atacan.izmir.opendata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.atacan.izmir.opendata.cache.MemoryCache;
import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.retry.RetryConfig;
import com.atacan.izmir.opendata.retry.RetryInterceptor;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReliabilityAndSecurityTest {

  private MockWebServer mockWebServer;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testMemoryCacheEvictionAndClear() {
    MemoryCache cache = new MemoryCache(Duration.ofSeconds(60), 2);
    cache.put("a", "1");
    cache.put("b", "2");
    cache.put("c", "3");

    assertTrue(cache.get("a", String.class).isEmpty());
    assertEquals("2", cache.get("b", String.class).orElseThrow());
    assertEquals(2, cache.size());
    cache.clear();
    assertEquals(0, cache.size());
  }

  @Test
  void testClientCachesResponsesWhenEnabled() {
    mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));
    mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

    IzmirDataClient client =
        IzmirDataClientBuilder.builder()
            .baseUrl(mockWebServer.url("/").toString())
            .cache(true)
            .build();

    client.eczaneler().getNobetciList();
    client.eczaneler().getNobetciList();
    assertEquals(1, mockWebServer.getRequestCount());

    client.clearCache();
    client.eczaneler().getNobetciList();
    assertEquals(2, mockWebServer.getRequestCount());
  }

  @Test
  void testRetryInterceptorRetries503AndSucceeds() {
    mockWebServer.enqueue(new MockResponse().setResponseCode(503).addHeader("Retry-After", "0"));
    mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

    RetryConfig config =
        new RetryConfig(2, 5L, 10L, RetryConfig.DEFAULT_STATUS_CODES, false, 1000L);
    IzmirDataClient client =
        IzmirDataClientBuilder.builder()
            .baseUrl(mockWebServer.url("/").toString())
            .retry(config)
            .build();

    assertEquals(0, client.eczaneler().getNobetciList().size());
    assertEquals(2, mockWebServer.getRequestCount());
  }

  @Test
  void testParseRetryAfterHeader() {
    assertEquals(5000L, RetryInterceptor.parseRetryAfterMs("5"));
    assertEquals(0L, RetryInterceptor.parseRetryAfterMs("0"));
    assertNull(RetryInterceptor.parseRetryAfterMs("-2"));
    assertNull(RetryInterceptor.parseRetryAfterMs("invalid"));
  }

  @Test
  void testApiClientBlocksPathTraversalAndSsrf() {
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), new ObjectMapper(), mockWebServer.url("/").toString());

    assertThrows(
        IllegalArgumentException.class,
        () -> apiClient.get("../secret", new TypeReference<List<Object>>() {}));
    assertThrows(
        IllegalArgumentException.class,
        () -> apiClient.get("http://169.254.169.254/latest", new TypeReference<List<Object>>() {}));
  }
}
