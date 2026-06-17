package com.atacan.izmir.opendata.service.plaj;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface PlajService {
    OnemliYerWrapper<DefaultOnemliYer> getPlajlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getPlajlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getHamamlarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getHamamlarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getKaplicalarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getKaplicalarListAsync();
    OnemliYerWrapper<DefaultOnemliYer> getFuarList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getFuarListAsync();
}
