package com.atacan.izmir.opendata.service.egitim;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface EgitimService {
    OnemliYerWrapper<DefaultOnemliYer> getEngelliOkullariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEngelliOkullariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAnaokullarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAnaokullarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getEtutMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEtutMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getHalkEgitimList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHalkEgitimListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getIlkokullarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIlkokullarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKolejlerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKolejlerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getLiselerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getLiselerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMeslekLiseleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeslekLiseleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getOrtaokullarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOrtaokullarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getSanatOkullariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSanatOkullariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getUniversitelerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getUniversitelerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMilliEgitimList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMilliEgitimListAsync();
}
