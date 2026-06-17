package com.atacan.izmir.opendata.service.pazarlar;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class PazarlarServiceImpl implements PazarlarService {

    private final ApiClient apiClient;

    public PazarlarServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getList() {
        return apiClient.get("/ibb/cbs/pazaryerleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync() {
        return apiClient.getAsync("/ibb/cbs/pazaryerleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
