package com.atacan.izmir.opendata.service.saglik;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.concurrent.CompletableFuture;

public class SaglikServiceImpl implements SaglikService {

  private final ApiClient apiClient;

  public SaglikServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAcilYardimIstasyonlariList() {
    return apiClient.get(
        "/ibb/cbs/acilyardimistasyonu", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getAcilYardimIstasyonlariListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/acilyardimistasyonu", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAileSagligiMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/ailesagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAileSagligiMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/ailesagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAgizDisSagligiMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/agizvedissagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getAgizDisSagligiMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/agizvedissagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getAnaCocukSagligiMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/anacocuksagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getAnaCocukSagligiMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/anacocuksagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getDalMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/dalmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDalMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/dalmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getHastanelerList() {
    return apiClient.get(
        "/ibb/cbs/hastaneler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHastanelerListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/hastaneler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getKanMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/kanmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKanMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/kanmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getLaboratuvarlarList() {
    return apiClient.get(
        "/ibb/cbs/laboratuvarlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getLaboratuvarlarListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/laboratuvarlar", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getPolikliniklerList() {
    return apiClient.get(
        "/ibb/cbs/poliklinikler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPolikliniklerListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/poliklinikler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getTipMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/tipmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTipMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/tipmerkezleri", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getToplumSagligiMerkezleriList() {
    return apiClient.get(
        "/ibb/cbs/toplumsagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getToplumSagligiMerkezleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/toplumsagligimerkezleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getVeremSavasDispanserleriList() {
    return apiClient.get(
        "/ibb/cbs/veremsavasdispanserleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>>
      getVeremSavasDispanserleriListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/veremsavasdispanserleri",
        new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public OnemliYerWrapper<DefaultOnemliYer> getVeterinerliklerList() {
    return apiClient.get(
        "/ibb/cbs/veterinerlikler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }

  @Override
  public CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getVeterinerliklerListAsync() {
    return apiClient.getAsync(
        "/ibb/cbs/veterinerlikler", new TypeReference<OnemliYerWrapper<DefaultOnemliYer>>() {});
  }
}
