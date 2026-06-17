package com.atacan.izmir.opendata.service.sosyal;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface SosyalService {
    OnemliYerWrapper<DefaultOnemliYer> getAileDayanismaMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAileDayanismaMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getCocukGenclikMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getCocukGenclikMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getCocukYuvalariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getCocukYuvalariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getHuzurevleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHuzurevleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getToplumMerkezleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getToplumMerkezleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getYetistirmeYurtlariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getYetistirmeYurtlariListAsync();
}
