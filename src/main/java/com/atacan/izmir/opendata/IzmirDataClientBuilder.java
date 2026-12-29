package com.atacan.izmir.opendata;

import com.atacan.izmir.opendata.cache.CacheProvider;
import com.atacan.izmir.opendata.cache.MemoryCache;
import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.retry.RetryConfig;
import com.atacan.izmir.opendata.retry.RetryInterceptor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.Duration;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/** Builder class for creating an IzmirDataClient instance with cache, retry, and CKAN support. */
public class IzmirDataClientBuilder {

  private static final String DEFAULT_BASE_URL = "https://openapi.izmir.bel.tr/api";

  private String baseUrl = DEFAULT_BASE_URL;
  private String ckanBaseUrl = ApiClient.DEFAULT_CKAN_BASE_URL;
  private String apiKey;
  private Duration timeout = Duration.ofSeconds(30);
  private CacheProvider cacheProvider;
  private RetryConfig retryConfig;

  public static IzmirDataClientBuilder builder() {
    return new IzmirDataClientBuilder();
  }

  public IzmirDataClientBuilder baseUrl(String baseUrl) {
    this.baseUrl = baseUrl;
    return this;
  }

  public IzmirDataClientBuilder ckanBaseUrl(String ckanBaseUrl) {
    this.ckanBaseUrl = ckanBaseUrl;
    return this;
  }

  public IzmirDataClientBuilder apiKey(String apiKey) {
    this.apiKey = apiKey;
    return this;
  }

  public IzmirDataClientBuilder timeout(Duration timeout) {
    this.timeout = timeout;
    return this;
  }

  public IzmirDataClientBuilder cache(boolean enabled) {
    this.cacheProvider = enabled ? new MemoryCache() : null;
    return this;
  }

  public IzmirDataClientBuilder cache(Duration ttl, int maxItems) {
    this.cacheProvider = new MemoryCache(ttl, maxItems);
    return this;
  }

  public IzmirDataClientBuilder cache(CacheProvider provider) {
    this.cacheProvider = provider;
    return this;
  }

  public IzmirDataClientBuilder retry(boolean enabled) {
    this.retryConfig = enabled ? RetryConfig.defaults() : null;
    return this;
  }

  public IzmirDataClientBuilder retry(RetryConfig config) {
    this.retryConfig = config;
    return this;
  }

  public IzmirDataClient build() {
    OkHttpClient.Builder httpClientBuilder =
        new OkHttpClient.Builder()
            .connectTimeout(timeout)
            .readTimeout(timeout)
            .writeTimeout(timeout);

    if (retryConfig != null && retryConfig.maxRetries() > 0) {
      httpClientBuilder.addInterceptor(new RetryInterceptor(retryConfig));
    }

    if (apiKey != null && !apiKey.isEmpty()) {
      httpClientBuilder.addInterceptor(
          chain -> {
            Request original = chain.request();
            Request request =
                original
                    .newBuilder()
                    .header("Authorization", "Bearer " + apiKey)
                    .method(original.method(), original.body())
                    .build();
            return chain.proceed(request);
          });
    }

    ObjectMapper objectMapper =
        new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    ApiClient apiClient =
        new ApiClient(httpClientBuilder.build(), objectMapper, baseUrl, ckanBaseUrl, cacheProvider);

    return new IzmirDataClientImpl(apiClient);
  }
}
