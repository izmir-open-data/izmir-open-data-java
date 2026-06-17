package com.atacan.izmir.opendata.service.pazarlar;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface PazarlarService {
    OnemliYerWrapper<DefaultOnemliYer> getList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getListAsync();
}
