package com.atacan.izmir.opendata.service.hizmet;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface HizmetService {
    OnemliYerWrapper<DefaultOnemliYer> getHizmetNoktaList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHizmetNoktaListAsync();
}
