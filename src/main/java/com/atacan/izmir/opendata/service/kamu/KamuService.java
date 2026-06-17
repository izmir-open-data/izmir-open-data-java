package com.atacan.izmir.opendata.service.kamu;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface KamuService {
    OnemliYerWrapper<DefaultOnemliYer> getBankalarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBankalarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getBelediyelerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBelediyelerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getBolgeMudurlukleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBolgeMudurlukleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getDefterdarliklarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDefterdarliklarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getDerneklerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDerneklerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getEvlendirmeDaireleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getEvlendirmeDaireleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getIlIlceMudurlukleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIlIlceMudurlukleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getItfaiyeGruplariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getItfaiyeGruplariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKonsolosluklarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKonsolosluklarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMeslekOdalariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeslekOdalariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getNoterlerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNoterlerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getNufusMudurlukleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNufusMudurlukleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getPttList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPttListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTurizmDanismaList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTurizmDanismaListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getVergiDaireleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getVergiDaireleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMaskematikNoktalariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMaskematikNoktalariListAsync();
}
