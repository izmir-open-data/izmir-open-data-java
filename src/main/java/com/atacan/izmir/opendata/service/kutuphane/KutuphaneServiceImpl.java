package com.atacan.izmir.opendata.service.kutuphane;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class KutuphaneServiceImpl implements KutuphaneService {

    private final ApiClient apiClient;

    public KutuphaneServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKutuphanelerList() {
        return apiClient.get("/ibb/cbs/kutuphaneler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKutuphanelerListAsync() {
        return apiClient.getAsync("/ibb/cbs/kutuphaneler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKulturMerkezleriList() {
        return apiClient.get("/ibb/cbs/kulturmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKulturMerkezleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/kulturmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getOperaVeBaleList() {
        return apiClient.get("/ibb/cbs/operavebale", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOperaVeBaleListAsync() {
        return apiClient.getAsync("/ibb/cbs/operavebale", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getGaleriVeSalonlarList() {
        return apiClient.get("/ibb/cbs/galerivesalonlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getGaleriVeSalonlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/galerivesalonlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getSenfoniOrkestrasiList() {
        return apiClient.get("/ibb/cbs/senfoniorkestrasi", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSenfoniOrkestrasiListAsync() {
        return apiClient.getAsync("/ibb/cbs/senfoniorkestrasi", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getSinemalarList() {
        return apiClient.get("/ibb/cbs/sinemalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSinemalarListAsync() {
        return apiClient.getAsync("/ibb/cbs/sinemalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getTiyatrolarList() {
        return apiClient.get("/ibb/cbs/tiyatrolar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTiyatrolarListAsync() {
        return apiClient.getAsync("/ibb/cbs/tiyatrolar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMuzelerList() {
        return apiClient.get("/ibb/cbs/muzeler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMuzelerListAsync() {
        return apiClient.getAsync("/ibb/cbs/muzeler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
