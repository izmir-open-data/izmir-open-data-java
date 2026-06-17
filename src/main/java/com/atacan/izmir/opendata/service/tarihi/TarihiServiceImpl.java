package com.atacan.izmir.opendata.service.tarihi;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class TarihiServiceImpl implements TarihiService {

    private final ApiClient apiClient;

    public TarihiServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getAntikKentlerList() {
        return apiClient.get("/ibb/cbs/antikkentler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAntikKentlerListAsync() {
        return apiClient.getAsync("/ibb/cbs/antikkentler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getAntikKentYapilariList() {
        return apiClient.get("/ibb/cbs/antikkentyapilari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAntikKentYapilariListAsync() {
        return apiClient.getAsync("/ibb/cbs/antikkentyapilari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKoskVeKonaklarList() {
        return apiClient.get("/ibb/cbs/koskvekonaklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKoskVeKonaklarListAsync() {
        return apiClient.getAsync("/ibb/cbs/koskvekonaklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKuleAnitHeykellerList() {
        return apiClient.get("/ibb/cbs/kuleanitveheykeller", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKuleAnitHeykellerListAsync() {
        return apiClient.getAsync("/ibb/cbs/kuleanitveheykeller", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getTarihiCarsiHanlarList() {
        return apiClient.get("/ibb/cbs/tarihicarsivehanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiCarsiHanlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/tarihicarsivehanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getTarihiSuYapilariList() {
        return apiClient.get("/ibb/cbs/tarihisuyapilari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiSuYapilariListAsync() {
        return apiClient.getAsync("/ibb/cbs/tarihisuyapilari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getTarihiYapilarList() {
        return apiClient.get("/ibb/cbs/tarihiyapilar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiYapilarListAsync() {
        return apiClient.getAsync("/ibb/cbs/tarihiyapilar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
