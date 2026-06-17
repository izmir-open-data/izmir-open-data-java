package com.atacan.izmir.opendata.service.spor;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class SporServiceImpl implements SporService {

    private final ApiClient apiClient;

    public SporServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Deprecated
    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getHipodromList() {
        return apiClient.get("/ibb/cbs/hipodrom", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Deprecated
    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHipodromListAsync() {
        return apiClient.getAsync("/ibb/cbs/hipodrom", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Deprecated
    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getSporSalonlariList() {
        return apiClient.get("/ibb/cbs/sporsalonlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Deprecated
    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSporSalonlariListAsync() {
        return apiClient.getAsync("/ibb/cbs/sporsalonlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Deprecated
    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getStadyumlarList() {
        return apiClient.get("/ibb/cbs/stadyumlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Deprecated
    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getStadyumlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/stadyumlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
