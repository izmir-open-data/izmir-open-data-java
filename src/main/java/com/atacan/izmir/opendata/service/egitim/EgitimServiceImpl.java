package com.atacan.izmir.opendata.service.egitim;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class EgitimServiceImpl implements EgitimService {

    private final ApiClient apiClient;

    public EgitimServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getEngelliOkullariList() {
        return apiClient.get("/ibb/cbs/engelliokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEngelliOkullariListAsync() {
        return apiClient.getAsync("/ibb/cbs/engelliokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getAnaokullarList() {
        return apiClient.get("/ibb/cbs/anaokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAnaokullarListAsync() {
        return apiClient.getAsync("/ibb/cbs/anaokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getEtutMerkezleriList() {
        return apiClient.get("/ibb/cbs/etutmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEtutMerkezleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/etutmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getHalkEgitimList() {
        return apiClient.get("/ibb/cbs/halkegitim", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHalkEgitimListAsync() {
        return apiClient.getAsync("/ibb/cbs/halkegitim", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getIlkokullarList() {
        return apiClient.get("/ibb/cbs/ilkokullar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIlkokullarListAsync() {
        return apiClient.getAsync("/ibb/cbs/ilkokullar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKolejlerList() {
        return apiClient.get("/ibb/cbs/kolejler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKolejlerListAsync() {
        return apiClient.getAsync("/ibb/cbs/kolejler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getLiselerList() {
        return apiClient.get("/ibb/cbs/liseler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getLiselerListAsync() {
        return apiClient.getAsync("/ibb/cbs/liseler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMeslekLiseleriList() {
        return apiClient.get("/ibb/cbs/meslekliseleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeslekLiseleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/meslekliseleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getOrtaokullarList() {
        return apiClient.get("/ibb/cbs/ortaokullar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOrtaokullarListAsync() {
        return apiClient.getAsync("/ibb/cbs/ortaokullar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getSanatOkullariList() {
        return apiClient.get("/ibb/cbs/sanatokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSanatOkullariListAsync() {
        return apiClient.getAsync("/ibb/cbs/sanatokullari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getUniversitelerList() {
        return apiClient.get("/ibb/cbs/universiteler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getUniversitelerListAsync() {
        return apiClient.getAsync("/ibb/cbs/universiteler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMilliEgitimList() {
        return apiClient.get("/ibb/cbs/milliegitim", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMilliEgitimListAsync() {
        return apiClient.getAsync("/ibb/cbs/milliegitim", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
