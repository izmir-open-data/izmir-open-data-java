package com.atacan.izmir.opendata.service.tren;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class TrenServiceImpl implements TrenService {

  private final ApiClient apiClient;

  public TrenServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getTrenGarlariList() {
    return apiClient.get(
        "/ibb/cbs/trengarlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTrenGarlariListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/trengarlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getHavaalaniList() {
    return apiClient.get(
        "/ibb/cbs/havaalani", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHavaalaniListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/havaalani", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getOtobusTerminalleriList() {
    return apiClient.get(
        "/ibb/cbs/otobusterminalleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOtobusTerminalleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/otobusterminalleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAracMuayeneIstasyonlariList() {
    return apiClient.get(
        "/ibb/cbs/aracmuayeneistasyonlari",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getAracMuayeneIstasyonlariListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/aracmuayeneistasyonlari",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }
}
