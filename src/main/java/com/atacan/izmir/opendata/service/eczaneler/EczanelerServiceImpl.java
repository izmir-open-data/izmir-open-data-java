package com.atacan.izmir.opendata.service.eczaneler;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class EczanelerServiceImpl implements EczanelerService {

    private final ApiClient apiClient;

    public EczanelerServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public java.util.List<Object> getNobetciList() {
        return apiClient.get("/ibb/nobetcieczaneler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getNobetciListAsync() {
        return apiClient.getAsync("/ibb/nobetcieczaneler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public java.util.List<Object> getList() {
        return apiClient.get("/ibb/eczaneler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getListAsync() {
        return apiClient.getAsync("/ibb/eczaneler", new TypeReference<java.util.List<Object>>() {});
    }

}
