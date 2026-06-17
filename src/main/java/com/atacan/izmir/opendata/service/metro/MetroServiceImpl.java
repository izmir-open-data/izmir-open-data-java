package com.atacan.izmir.opendata.service.metro;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class MetroServiceImpl implements MetroService {

    private final ApiClient apiClient;

    public MetroServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public java.util.List<Object> getIstasyonList() {
        return apiClient.get("/metro/istasyonlar", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getIstasyonListAsync() {
        return apiClient.getAsync("/metro/istasyonlar", new TypeReference<java.util.List<Object>>() {});
    }

}
