package com.atacan.izmir.opendata.service.spor;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface SporService {
    OnemliYerWrapper<DefaultOnemliYer> getHipodromList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHipodromListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getSporSalonlariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSporSalonlariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getStadyumlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getStadyumlarListAsync();
}
