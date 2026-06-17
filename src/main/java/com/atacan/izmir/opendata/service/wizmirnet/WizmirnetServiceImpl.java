package com.atacan.izmir.opendata.service.wizmirnet;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class WizmirnetServiceImpl implements WizmirnetService {

    private final ApiClient apiClient;

    public WizmirnetServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getList() {
        return apiClient.get("/ibb/cbs/wizmirnetnoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync() {
        return apiClient.getAsync("/ibb/cbs/wizmirnetnoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
