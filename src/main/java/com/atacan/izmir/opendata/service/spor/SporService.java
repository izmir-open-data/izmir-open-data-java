package com.atacan.izmir.opendata.service.spor;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface SporService {
    @Deprecated
    OnemliYerWrapper<DefaultOnemliYer> getHipodromList();
    @Deprecated
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHipodromListAsync();
    @Deprecated
    OnemliYerWrapper<DefaultOnemliYer> getSporSalonlariList();
    @Deprecated
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getSporSalonlariListAsync();
    @Deprecated
    OnemliYerWrapper<DefaultOnemliYer> getStadyumlarList();
    @Deprecated
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getStadyumlarListAsync();
}
