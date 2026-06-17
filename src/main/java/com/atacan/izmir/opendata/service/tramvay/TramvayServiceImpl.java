package com.atacan.izmir.opendata.service.tramvay;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class TramvayServiceImpl implements TramvayService {

    private final ApiClient apiClient;

    public TramvayServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public java.util.List<Object> getHatList() {
        return apiClient.get("/tramvay/hatlar", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getHatListAsync() {
        return apiClient.getAsync("/tramvay/hatlar", new TypeReference<java.util.List<Object>>() {});
    }

    @Deprecated
    @Override
    public java.util.List<Object> getSeferList() {
        return apiClient.get("/tramvay/seferler", new TypeReference<java.util.List<Object>>() {});
    }

    @Deprecated
    @Override
    public CompletableFuture<java.util.List<Object>> getSeferListAsync() {
        return apiClient.getAsync("/tramvay/seferler", new TypeReference<java.util.List<Object>>() {});
    }

}
