package com.atacan.izmir.opendata.service.taksi;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class TaksiServiceImpl implements TaksiService {

    private final ApiClient apiClient;

    public TaksiServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getDurakList() {
        return apiClient.get("/ibb/cbs/taksiduraklari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDurakListAsync() {
        return apiClient.getAsync("/ibb/cbs/taksiduraklari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
