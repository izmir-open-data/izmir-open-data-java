package com.atacan.izmir.opendata.service.hizmet;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class HizmetServiceImpl implements HizmetService {

    private final ApiClient apiClient;

    public HizmetServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getHizmetNoktaList() {
        return apiClient.get("/ibb/cbs/izbbhizmetnoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHizmetNoktaListAsync() {
        return apiClient.getAsync("/ibb/cbs/izbbhizmetnoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
