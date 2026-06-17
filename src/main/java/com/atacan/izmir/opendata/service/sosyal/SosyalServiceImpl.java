package com.atacan.izmir.opendata.service.sosyal;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class SosyalServiceImpl implements SosyalService {

  private final ApiClient apiClient;

  public SosyalServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAileDayanismaMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/ailedayanismamerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getAileDayanismaMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/ailedayanismamerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getCocukGenclikMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/cocukvegenclikmerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getCocukGenclikMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/cocukvegenclikmerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getCocukYuvalariList() {
    return apiClient.get(
        "/ibb/cbs/cocukyuvalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getCocukYuvalariListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/cocukyuvalari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getHuzurevleriList() {
    return apiClient.get(
        "/ibb/cbs/huzurevleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHuzurevleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/huzurevleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getToplumMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/toplummerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getToplumMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/toplummerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getYetistirmeYurtlariList() {
    return apiClient.get(
        "/ibb/cbs/yetistirmeyurtlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getYetistirmeYurtlariListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/yetistirmeyurtlari", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }
}
