package com.atacan.izmir.opendata.service.izmirimkart;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class IzmirimkartServiceImpl implements IzmirimkartService {

    private final ApiClient apiClient;

    public IzmirimkartServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

}
