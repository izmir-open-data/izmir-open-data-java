package com.atacan.izmir.opendata.service.afetler;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface AfetlerService {
    OnemliYerWrapper<DefaultOnemliYer> getAcilDurumToplanmaAlanlari();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getAcilDurumToplanmaAlanlariAsync();
}
