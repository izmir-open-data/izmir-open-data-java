package com.atacan.izmir.opendata.service.etkinlikler;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class EtkinliklerServiceImpl implements EtkinliklerService {

    private final ApiClient apiClient;

    public EtkinliklerServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public java.util.List<Object> getList() {
        return apiClient.get("/ibb/kultursanat/etkinlikler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getListAsync() {
        return apiClient.getAsync("/ibb/kultursanat/etkinlikler", new TypeReference<java.util.List<Object>>() {});
    }

}
