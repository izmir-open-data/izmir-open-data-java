package com.atacan.izmir.opendata.service.tramvay;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface TramvayService {
    java.util.List<Object> getHatList();
    CompletableFuture<java.util.List<Object>> getHatListAsync();
    @Deprecated
    java.util.List<Object> getSeferList();
    @Deprecated
    CompletableFuture<java.util.List<Object>> getSeferListAsync();
}
