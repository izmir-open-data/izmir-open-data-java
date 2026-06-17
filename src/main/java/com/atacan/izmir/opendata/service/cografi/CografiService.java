package com.atacan.izmir.opendata.service.cografi;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface CografiService {
    OnemliYerWrapper<DefaultOnemliYer> getAdaYarimadaList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAdaYarimadaListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getBurunlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getBurunlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getDagTepeList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDagTepeListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getGollerList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getGollerListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKorfezKoylarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKorfezKoylarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getNehirCaylarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getNehirCaylarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getOrmanlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOrmanlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getMeydanlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getMeydanlarListAsync();
}
