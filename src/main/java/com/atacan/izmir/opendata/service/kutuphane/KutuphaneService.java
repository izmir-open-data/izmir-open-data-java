package com.atacan.izmir.opendata.service.kutuphane;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface KutuphaneService {
    OnemliYerWrapper<DefaultOnemliYer> getKutuphanelerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKutuphanelerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKulturMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKulturMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getOperaVeBaleList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOperaVeBaleListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getGaleriVeSalonlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getGaleriVeSalonlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getSenfoniOrkestrasiList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSenfoniOrkestrasiListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getSinemalarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSinemalarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTiyatrolarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTiyatrolarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMuzelerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMuzelerListAsync();
}
