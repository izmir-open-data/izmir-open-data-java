package com.atacan.izmir.opendata.service.izsu;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class IzsuServiceImpl implements IzsuService {

    private final ApiClient apiClient;

    public IzsuServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public java.util.List<Object> getSuUretimiDagilimi() {
        return apiClient.get("/izsu/suuretiminindagilimi", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getSuUretimiDagilimiAsync() {
        return apiClient.getAsync("/izsu/suuretiminindagilimi", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public Object getGunlukSuUretimi() {
        return apiClient.get("/izsu/gunluksuuretimi", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getGunlukSuUretimiAsync() {
        return apiClient.getAsync("/izsu/gunluksuuretimi", new TypeReference<Object>() {});
    }

    @Override
    public java.util.List<Object> getBarajDolulukOranlari() {
        return apiClient.get("/izsu/barajdurum", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getBarajDolulukOranlariAsync() {
        return apiClient.getAsync("/izsu/barajdurum", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public Object getHaftalikSuAnalizi() {
        return apiClient.get("/izsu/haftaliksuanalizleri", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getHaftalikSuAnaliziAsync() {
        return apiClient.getAsync("/izsu/haftaliksuanalizleri", new TypeReference<Object>() {});
    }

    @Override
    public Object getBarajSuKaliteRaporlari() {
        return apiClient.get("/izsu/barajsukaliteraporlari", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getBarajSuKaliteRaporlariAsync() {
        return apiClient.getAsync("/izsu/barajsukaliteraporlari", new TypeReference<Object>() {});
    }

    @Override
    public java.util.List<Object> getArizaKaynakliKesintiList() {
        return apiClient.get("/izsu/arizakaynaklisukesintileri", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getArizaKaynakliKesintiListAsync() {
        return apiClient.getAsync("/izsu/arizakaynaklisukesintileri", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public java.util.List<Object> getBarajVeKuyuList() {
        return apiClient.get("/izsu/barajvekuyular", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getBarajVeKuyuListAsync() {
        return apiClient.getAsync("/izsu/barajvekuyular", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public java.util.List<Object> getIzsuSubeList() {
        return apiClient.get("/izsu/subeler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getIzsuSubeListAsync() {
        return apiClient.getAsync("/izsu/subeler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public java.util.List<Object> getIzsuVezneList() {
        return apiClient.get("/izsu/vezneler", new TypeReference<java.util.List<Object>>() {});
    }

    @Override
    public CompletableFuture<java.util.List<Object>> getIzsuVezneListAsync() {
        return apiClient.getAsync("/izsu/vezneler", new TypeReference<java.util.List<Object>>() {});
    }

}
