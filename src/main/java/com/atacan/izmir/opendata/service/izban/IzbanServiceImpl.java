package com.atacan.izmir.opendata.service.izban;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class IzbanServiceImpl implements IzbanService {

    private final ApiClient apiClient;

    public IzbanServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public Object getIstasyonList() {
        return apiClient.get("/izban/istasyonlar", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getIstasyonListAsync() {
        return apiClient.getAsync("/izban/istasyonlar", new TypeReference<Object>() {});
    }

}
