package com.atacan.izmir.opendata.service.cografi;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class CografiServiceImpl implements CografiService {

    private final ApiClient apiClient;

    public CografiServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getAdaYarimadaList() {
        return apiClient.get("/ibb/cbs/adayarimada", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAdaYarimadaListAsync() {
        return apiClient.getAsync("/ibb/cbs/adayarimada", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getBurunlarList() {
        return apiClient.get("/ibb/cbs/burunlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBurunlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/burunlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getDagTepeList() {
        return apiClient.get("/ibb/cbs/dagtepe", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDagTepeListAsync() {
        return apiClient.getAsync("/ibb/cbs/dagtepe", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getGollerList() {
        return apiClient.get("/ibb/cbs/goller", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getGollerListAsync() {
        return apiClient.getAsync("/ibb/cbs/goller", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKorfezKoylarList() {
        return apiClient.get("/ibb/cbs/korfezvekoylar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKorfezKoylarListAsync() {
        return apiClient.getAsync("/ibb/cbs/korfezvekoylar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getNehirCaylarList() {
        return apiClient.get("/ibb/cbs/nehirvecaylar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNehirCaylarListAsync() {
        return apiClient.getAsync("/ibb/cbs/nehirvecaylar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getOrmanlarList() {
        return apiClient.get("/ibb/cbs/ormanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOrmanlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/ormanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMeydanlarList() {
        return apiClient.get("/ibb/cbs/meydanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeydanlarListAsync() {
        return apiClient.getAsync("/ibb/cbs/meydanlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
