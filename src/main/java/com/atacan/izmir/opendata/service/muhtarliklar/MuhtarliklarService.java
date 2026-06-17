package com.atacan.izmir.opendata.service.muhtarliklar;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface MuhtarliklarService {
    OnemliYerWrapper<DefaultOnemliYer> getList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync();
}
