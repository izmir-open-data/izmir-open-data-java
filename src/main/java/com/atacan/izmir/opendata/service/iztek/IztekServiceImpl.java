package com.atacan.izmir.opendata.service.iztek;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class IztekServiceImpl implements IztekService {

    private final ApiClient apiClient;

    public IztekServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public Object getAskidaIzmirimKartIstatistik() {
        return apiClient.get("/iztek/askidaizmirimkart", new TypeReference<Object>() {});
    }

    @Override
    public CompletableFuture<Object> getAskidaIzmirimKartIstatistikAsync() {
        return apiClient.getAsync("/iztek/askidaizmirimkart", new TypeReference<Object>() {});
    }

}
