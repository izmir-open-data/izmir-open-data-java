package com.atacan.izmir.opendata.service.muhtarliklar;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class MuhtarliklarServiceImpl implements MuhtarliklarService {

    private final ApiClient apiClient;

    public MuhtarliklarServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getList() {
        return apiClient.get("/ibb/cbs/muhtarliklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync() {
        return apiClient.getAsync("/ibb/cbs/muhtarliklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
