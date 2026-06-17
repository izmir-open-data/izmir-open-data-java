package com.atacan.izmir.opendata.service.eczaneler;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface EczanelerService {
    java.util.List<Object> getNobetciList();
    CompletableFuture<java.util.List<Object>> getNobetciListAsync();
    java.util.List<Object> getList();
    CompletableFuture<java.util.List<Object>> getListAsync();
}
