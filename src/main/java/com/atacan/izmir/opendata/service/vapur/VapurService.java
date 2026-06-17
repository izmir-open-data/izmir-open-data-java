package com.atacan.izmir.opendata.service.vapur;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface VapurService {
    Object getCalismaGunleri();
    CompletableFuture<Object> getCalismaGunleriAsync();
    java.util.List<Object> getIskeleList();
    CompletableFuture<java.util.List<Object>> getIskeleListAsync();
}
