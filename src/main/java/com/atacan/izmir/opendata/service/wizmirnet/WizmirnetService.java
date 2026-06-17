package com.atacan.izmir.opendata.service.wizmirnet;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface WizmirnetService {
    OnemliYerWrapper<DefaultOnemliYer> getList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync();
}
