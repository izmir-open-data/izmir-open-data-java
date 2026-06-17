package com.atacan.izmir.opendata.service.bisim;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class BisimServiceImpl implements BisimService {

    private final ApiClient apiClient;

    public BisimServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getIstasyonList() {
        return apiClient.get("/izulas/bisim/istasyonlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIstasyonListAsync() {
        return apiClient.getAsync("/izulas/bisim/istasyonlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
