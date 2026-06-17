package com.atacan.izmir.opendata.service.bisim;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface BisimService {
    OnemliYerWrapper<DefaultOnemliYer> getIstasyonList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getIstasyonListAsync();
}
