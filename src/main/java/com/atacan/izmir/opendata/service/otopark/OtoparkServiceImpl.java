package com.atacan.izmir.opendata.service.otopark;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class OtoparkServiceImpl implements OtoparkService {

    private final ApiClient apiClient;

    public OtoparkServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Deprecated
    @Override
    public java.util.List<Object> getList() {
        return apiClient.get("/izum/otoparklar", new TypeReference<java.util.List<Object>>() {});
    }

    @Deprecated
    @Override
    public CompletableFuture<java.util.List<Object>> getListAsync() {
        return apiClient.getAsync("/izum/otoparklar", new TypeReference<java.util.List<Object>>() {});
    }

}
