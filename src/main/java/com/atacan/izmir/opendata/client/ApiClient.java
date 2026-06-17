package com.atacan.izmir.opendata.client;

import com.atacan.izmir.opendata.exception.IzmirApiException;
import com.atacan.izmir.opendata.exception.IzmirNetworkException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

/**
 * Core HTTP Client wrapping OkHttp and Jackson.
 */
public class ApiClient {

    private final OkHttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String baseUrl;

    public ApiClient(OkHttpClient httpClient, ObjectMapper objectMapper, String baseUrl) {
        this.httpClient = httpClient;
        this.objectMapper = objectMapper;
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }

    public <T> T get(String path, TypeReference<T> responseType) {
        Request request = new Request.Builder()
                .url(buildUrl(path))
                .get()
                .build();

        return executeRequest(request, responseType);
    }

    public <T> CompletableFuture<T> getAsync(String path, TypeReference<T> responseType) {
        Request request = new Request.Builder()
                .url(buildUrl(path))
                .get()
                .build();

        return executeRequestAsync(request, responseType);
    }

    private String buildUrl(String path) {
        if (path.startsWith("/")) {
            return baseUrl + path;
        }
        return baseUrl + "/" + path;
    }

    private <T> T executeRequest(Request request, TypeReference<T> responseType) {
        try (Response response = httpClient.newCall(request).execute()) {
            return handleResponse(response, responseType);
        } catch (IOException e) {
            throw new IzmirNetworkException("Network error while calling API: " + e.getMessage(), e);
        }
    }

    private <T> CompletableFuture<T> executeRequestAsync(Request request, TypeReference<T> responseType) {
        CompletableFuture<T> future = new CompletableFuture<>();

        httpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                future.completeExceptionally(new IzmirNetworkException("Network error while calling API: " + e.getMessage(), e));
            }

            @Override
            public void onResponse(Call call, Response response) {
                try {
                    T result = handleResponse(response, responseType);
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

    private <T> T handleResponse(Response response, TypeReference<T> responseType) throws IOException {
        int statusCode = response.code();
        String responseBody = response.body() != null ? response.body().string() : "";

        if (!response.isSuccessful()) {
            throw new IzmirApiException("API error occurred", statusCode, responseBody);
        }

        try {
            return objectMapper.readValue(responseBody, responseType);
        } catch (JsonProcessingException e) {
            throw new IzmirApiException("Failed to parse API response", statusCode, responseBody);
        }
    }
}
