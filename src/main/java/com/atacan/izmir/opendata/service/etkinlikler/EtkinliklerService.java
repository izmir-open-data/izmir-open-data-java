package com.atacan.izmir.opendata.service.etkinlikler;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface EtkinliklerService {
    java.util.List<Object> getList();
    CompletableFuture<java.util.List<Object>> getListAsync();
}
