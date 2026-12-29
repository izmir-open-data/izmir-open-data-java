package com.atacan.izmir.opendata.client;

import com.atacan.izmir.opendata.cache.CacheProvider;
import com.atacan.izmir.opendata.exception.IzmirApiException;
import com.atacan.izmir.opendata.exception.IzmirNetworkException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/** Core HTTP Client wrapping OkHttp, Jackson, SSRF path guards, CKAN, and optional TTL cache. */
public class ApiClient {

  public static final String DEFAULT_CKAN_BASE_URL = "https://acikveri.bizizmir.com/api/3/action";

  private final OkHttpClient httpClient;
  private final ObjectMapper objectMapper;
  private final String baseUrl;
  private final String ckanBaseUrl;
  private final CacheProvider cache;

  public ApiClient(OkHttpClient httpClient, ObjectMapper objectMapper, String baseUrl) {
    this(httpClient, objectMapper, baseUrl, DEFAULT_CKAN_BASE_URL, null);
  }

  public ApiClient(
      OkHttpClient httpClient,
      ObjectMapper objectMapper,
      String baseUrl,
      String ckanBaseUrl,
      CacheProvider cache) {
    this.httpClient = httpClient;
    this.objectMapper = objectMapper;
    this.baseUrl = trimTrailingSlash(baseUrl);
    this.ckanBaseUrl =
        trimTrailingSlash(ckanBaseUrl != null ? ckanBaseUrl : DEFAULT_CKAN_BASE_URL);
    this.cache = cache;
  }

  public CacheProvider cache() {
    return cache;
  }

  public void clearCache() {
    if (cache != null) {
      cache.clear();
    }
  }

  public <T> T get(String path, TypeReference<T> responseType) {
    String url = buildUrl(path);
    String cacheKey = "GET:" + url;
    Optional<T> cached = getFromCache(cacheKey);
    if (cached.isPresent()) {
      return cached.get();
    }
    Request request = new Request.Builder().url(url).get().build();
    T result = executeRequest(request, responseType, false);
    putInCache(cacheKey, result);
    return result;
  }

  public <T> CompletableFuture<T> getAsync(String path, TypeReference<T> responseType) {
    String url = buildUrl(path);
    String cacheKey = "GET:" + url;
    Optional<T> cached = getFromCache(cacheKey);
    if (cached.isPresent()) {
      return CompletableFuture.completedFuture(cached.get());
    }
    Request request = new Request.Builder().url(url).get().build();
    return executeRequestAsync(request, responseType, false)
        .thenApply(
            res -> {
              putInCache(cacheKey, res);
              return res;
            });
  }

  public <T> T getCkan(
      String action, Map<String, Object> params, TypeReference<T> responseType) {
    String url = buildCkanUrl(action, params);
    String cacheKey = "CKAN:" + url;
    Optional<T> cached = getFromCache(cacheKey);
    if (cached.isPresent()) {
      return cached.get();
    }
    Request request = new Request.Builder().url(url).get().build();
    T result = executeRequest(request, responseType, true);
    putInCache(cacheKey, result);
    return result;
  }

  public <T> CompletableFuture<T> getCkanAsync(
      String action, Map<String, Object> params, TypeReference<T> responseType) {
    String url = buildCkanUrl(action, params);
    String cacheKey = "CKAN:" + url;
    Optional<T> cached = getFromCache(cacheKey);
    if (cached.isPresent()) {
      return CompletableFuture.completedFuture(cached.get());
    }
    Request request = new Request.Builder().url(url).get().build();
    return executeRequestAsync(request, responseType, true)
        .thenApply(
            res -> {
              putInCache(cacheKey, res);
              return res;
            });
  }

  private String buildUrl(String path) {
    String normalized = assertSafePath(path);
    return baseUrl + "/" + normalized;
  }

  private String buildCkanUrl(String action, Map<String, Object> params) {
    String cleanAction = assertSafePath(action);
    HttpUrl parsed = HttpUrl.parse(ckanBaseUrl + "/" + cleanAction);
    if (parsed == null) {
      throw new IllegalArgumentException("Invalid CKAN URL for action: " + action);
    }
    HttpUrl.Builder urlBuilder = parsed.newBuilder();
    if (params != null) {
      for (Map.Entry<String, Object> entry : params.entrySet()) {
        if (entry.getValue() == null) {
          continue;
        }
        String value;
        if (entry.getValue() instanceof Map || entry.getValue() instanceof Iterable) {
          try {
            value = objectMapper.writeValueAsString(entry.getValue());
          } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to serialize CKAN param: " + entry.getKey());
          }
        } else {
          value = String.valueOf(entry.getValue());
        }
        urlBuilder.addQueryParameter(entry.getKey(), value);
      }
    }
    return urlBuilder.build().toString();
  }

  private static String assertSafePath(String path) {
    if (path == null) {
      throw new IllegalArgumentException("Path must not be null");
    }
    String normalized = path.replaceFirst("^/+", "");
    if (normalized.contains("..") || normalized.matches("^[a-zA-Z][a-zA-Z0-9+.-]*:.*")) {
      throw new IllegalArgumentException("Invalid or unsafe request path: " + path);
    }
    return normalized;
  }

  private static String trimTrailingSlash(String value) {
    return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
  }

  @SuppressWarnings("unchecked")
  private <T> Optional<T> getFromCache(String key) {
    if (cache == null) {
      return Optional.empty();
    }
    return cache.get(key, Object.class).map(v -> (T) v);
  }

  private void putInCache(String key, Object value) {
    if (cache != null && value != null) {
      cache.put(key, value);
    }
  }

  private <T> T executeRequest(
      Request request, TypeReference<T> responseType, boolean unwrapCkan) {
    try (Response response = httpClient.newCall(request).execute()) {
      return handleResponse(response, responseType, unwrapCkan);
    } catch (IOException e) {
      throw new IzmirNetworkException("Network error while calling API: " + e.getMessage(), e);
    }
  }

  private <T> CompletableFuture<T> executeRequestAsync(
      Request request, TypeReference<T> responseType, boolean unwrapCkan) {
    CompletableFuture<T> future = new CompletableFuture<>();

    httpClient
        .newCall(request)
        .enqueue(
            new Callback() {
              @Override
              public void onFailure(Call call, IOException e) {
                future.completeExceptionally(
                    new IzmirNetworkException(
                        "Network error while calling API: " + e.getMessage(), e));
              }

              @Override
              public void onResponse(Call call, Response response) {
                try {
                  T result = handleResponse(response, responseType, unwrapCkan);
                  future.complete(result);
                } catch (Exception e) {
                  future.completeExceptionally(e);
                } finally {
                  response.close();
                }
              }
            });

    return future;
  }

  private <T> T handleResponse(
      Response response, TypeReference<T> responseType, boolean unwrapCkan) throws IOException {
    int statusCode = response.code();
    String responseBody = response.body() != null ? response.body().string() : "";

    if (!response.isSuccessful()) {
      throw new IzmirApiException("API error occurred", statusCode, responseBody);
    }

    try {
      if (unwrapCkan) {
        JsonNode root = objectMapper.readTree(responseBody);
        if (!root.path("success").asBoolean(false)) {
          String errMsg = root.path("error").path("message").asText("CKAN API error");
          throw new IzmirApiException("CKAN error: " + errMsg, statusCode, responseBody);
        }
        return objectMapper.convertValue(root.get("result"), responseType);
      }
      return objectMapper.readValue(responseBody, responseType);
    } catch (JsonProcessingException | IllegalArgumentException e) {
      throw new IzmirApiException("Failed to parse API response", statusCode, responseBody);
    }
  }
}
