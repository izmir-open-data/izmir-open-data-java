package com.atacan.izmir.opendata.service.saglik;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface SaglikService {
    OnemliYerWrapper<DefaultOnemliYer> getAcilYardimIstasyonlariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAcilYardimIstasyonlariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAileSagligiMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAileSagligiMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAgizDisSagligiMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAgizDisSagligiMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAnaCocukSagligiMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAnaCocukSagligiMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getDalMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDalMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getHastanelerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHastanelerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKanMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKanMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getLaboratuvarlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getLaboratuvarlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getPolikliniklerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPolikliniklerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTipMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTipMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getToplumSagligiMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getToplumSagligiMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getVeremSavasDispanserleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getVeremSavasDispanserleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getVeterinerliklerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getVeterinerliklerListAsync();
}
