package com.atacan.izmir.opendata.service.trafik;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class TrafikServiceImpl implements TrafikService {

    private final ApiClient apiClient;

    public TrafikServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

}
