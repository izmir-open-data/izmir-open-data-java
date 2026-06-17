package com.atacan.izmir.opendata.service.vapur;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class VapurServiceImpl implements VapurService {

    private final ApiClient apiClient;

    public VapurServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public Object getCalismaGunleri() {
        return apiClient.get("/izdeniz/gunler", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getCalismaGunleriAsync() {
        return apiClient.getAsync("/izdeniz/gunler", new TypeReference<Object>() {});
    }

    @Override
    public java.util.List<Object> getIskeleList() {
        return apiClient.get("/izdeniz/iskeleler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getIskeleListAsync() {
        return apiClient.getAsync("/izdeniz/iskeleler", new TypeReference<java.util.List<Object>>() {});
    }

}
