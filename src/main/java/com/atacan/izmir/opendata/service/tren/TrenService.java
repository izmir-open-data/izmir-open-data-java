package com.atacan.izmir.opendata.service.tren;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface TrenService {
    OnemliYerWrapper<DefaultOnemliYer> getTrenGarlariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getTrenGarlariListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getHavaalaniList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHavaalaniListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getOtobusTerminalleriList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getOtobusTerminalleriListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getAracMuayeneIstasyonlariList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAracMuayeneIstasyonlariListAsync();
}
