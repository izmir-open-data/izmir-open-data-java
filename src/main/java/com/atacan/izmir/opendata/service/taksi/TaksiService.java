package com.atacan.izmir.opendata.service.taksi;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface TaksiService {
    OnemliYerWrapper<DefaultOnemliYer> getDurakList();
    CompletableFuture<OnemliYerWrapper<DefaultOnemliYer>> getDurakListAsync();
}
