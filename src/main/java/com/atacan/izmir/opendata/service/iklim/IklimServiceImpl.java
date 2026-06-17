package com.atacan.izmir.opendata.service.iklim;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class IklimServiceImpl implements IklimService {

    private final ApiClient apiClient;

    public IklimServiceImpl(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

}
