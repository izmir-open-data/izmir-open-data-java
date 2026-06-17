package com.atacan.izmir.opendata;

import com.atacan.izmir.opendata.client.ApiClient;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import java.time.Duration;

/**
 * Builder class for creating an IzmirDataClient instance.
 */
public class IzmirDataClientBuilder {

    private static final String DEFAULT_BASE_URL = "https://openapi.izmir.bel.tr/api";
    
    private String baseUrl = DEFAULT_BASE_URL;
    private String apiKey;
    private Duration timeout = Duration.ofSeconds(30);

    public static IzmirDataClientBuilder builder() {
        return new IzmirDataClientBuilder();
    }

    public IzmirDataClientBuilder baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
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

    public IzmirDataClient build() {
        OkHttpClient.Builder httpClientBuilder = new OkHttpClient.Builder()
                .connectTimeout(timeout)
                .readTimeout(timeout)
                .writeTimeout(timeout);

        if (apiKey != null && !apiKey.isEmpty()) {
            httpClientBuilder.addInterceptor(chain -> {
                Request original = chain.request();
                Request request = original.newBuilder()
                        .header("Authorization", "Bearer " + apiKey) // Replace with actual API key header name if different
                        .method(original.method(), original.body())
                        .build();
                return chain.proceed(request);
            });
        }

        ObjectMapper objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        ApiClient apiClient = new ApiClient(httpClientBuilder.build(), objectMapper, baseUrl);

        return new IzmirDataClientImpl(apiClient);
    }
}
