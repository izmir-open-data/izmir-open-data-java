package com.atacan.izmir.opendata.service.tarihi;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface TarihiService {
    OnemliYerWrapper<DefaultOnemliYer> getAntikKentlerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAntikKentlerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAntikKentYapilariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAntikKentYapilariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKoskVeKonaklarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKoskVeKonaklarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKuleAnitHeykellerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKuleAnitHeykellerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTarihiCarsiHanlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiCarsiHanlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTarihiSuYapilariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiSuYapilariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getTarihiYapilarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTarihiYapilarListAsync();
}
