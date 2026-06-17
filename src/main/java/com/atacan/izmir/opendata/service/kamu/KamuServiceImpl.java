package com.atacan.izmir.opendata.service.kamu;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class KamuServiceImpl implements KamuService {

    private final ApiClient apiClient;

    public KamuServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getBankalarList() {
        return apiClient.get("/ibb/cbs/bankalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBankalarListAsync() {
        return apiClient.getAsync("/ibb/cbs/bankalar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getBelediyelerList() {
        return apiClient.get("/ibb/cbs/belediyeler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBelediyelerListAsync() {
        return apiClient.getAsync("/ibb/cbs/belediyeler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getBolgeMudurlukleriList() {
        return apiClient.get("/ibb/cbs/bolgemudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBolgeMudurlukleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/bolgemudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getDefterdarliklarList() {
        return apiClient.get("/ibb/cbs/defterdarliklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDefterdarliklarListAsync() {
        return apiClient.getAsync("/ibb/cbs/defterdarliklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getDerneklerList() {
        return apiClient.get("/ibb/cbs/dernekler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDerneklerListAsync() {
        return apiClient.getAsync("/ibb/cbs/dernekler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getEvlendirmeDaireleriList() {
        return apiClient.get("/ibb/cbs/evlendirmedaireleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEvlendirmeDaireleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/evlendirmedaireleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getIlIlceMudurlukleriList() {
        return apiClient.get("/ibb/cbs/ilveilcemudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIlIlceMudurlukleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/ilveilcemudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getItfaiyeGruplariList() {
        return apiClient.get("/ibb/cbs/itfaiyegruplari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getItfaiyeGruplariListAsync() {
        return apiClient.getAsync("/ibb/cbs/itfaiyegruplari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getKonsolosluklarList() {
        return apiClient.get("/ibb/cbs/konsolosluklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKonsolosluklarListAsync() {
        return apiClient.getAsync("/ibb/cbs/konsolosluklar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMeslekOdalariList() {
        return apiClient.get("/ibb/cbs/meslekodalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeslekOdalariListAsync() {
        return apiClient.getAsync("/ibb/cbs/meslekodalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getNoterlerList() {
        return apiClient.get("/ibb/cbs/noterler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNoterlerListAsync() {
        return apiClient.getAsync("/ibb/cbs/noterler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getNufusMudurlukleriList() {
        return apiClient.get("/ibb/cbs/nufusmudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNufusMudurlukleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/nufusmudurlukleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getPttList() {
        return apiClient.get("/ibb/cbs/ptt", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPttListAsync() {
        return apiClient.getAsync("/ibb/cbs/ptt", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getTurizmDanismaList() {
        return apiClient.get("/ibb/cbs/turizmdanisma", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTurizmDanismaListAsync() {
        return apiClient.getAsync("/ibb/cbs/turizmdanisma", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getVergiDaireleriList() {
        return apiClient.get("/ibb/cbs/vergidaireleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getVergiDaireleriListAsync() {
        return apiClient.getAsync("/ibb/cbs/vergidaireleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public OnemliYerWrapper<DefaultOnemliYer> getMaskematikNoktalariList() {
        return apiClient.get("/ibb/cbs/maskematiknoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

    @Override
    public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMaskematikNoktalariListAsync() {
        return apiClient.getAsync("/ibb/cbs/maskematiknoktalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
    }

}
