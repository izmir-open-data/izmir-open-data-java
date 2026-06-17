package com.atacan.izmir.opendata.service.afetler;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class AfetlerServiceImpl implements AfetlerService {

  private final ApiClient apiClient;

  public AfetlerServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAcilDurumToplanmaAlanlari() {
    return apiClient.get(
        "/ibb/cbs/afetaciltoplanmaalani",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAcilDurumToplanmaAlanlariAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/afetaciltoplanmaalani",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }
}
