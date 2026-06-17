package com.atacan.izmir.opendata.service.plaj;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class PlajServiceImpl implements PlajService {

    private final ApiClient apiClient;

    public PlajServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getPlajlarList() {
        return apiClient.get("/ibb/cbs/plajlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPlajlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/plajlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getHamamlarList() {
        return apiClient.get("/ibb/cbs/hamamlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHamamlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/hamamlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKaplicalarList() {
        return apiClient.get("/ibb/cbs/kaplicalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKaplicalarListAsync() {
        return apiClient.getAsync("/ibb/cbs/kaplicalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getFuarList() {
        return apiClient.get("/ibb/cbs/fuar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getFuarListAsync() {
        return apiClient.getAsync("/ibb/cbs/fuar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
