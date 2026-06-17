package com.atacan.izmir.opendata.service.otopark;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface OtoparkService {
    java.util.List<Object> getList();
    CompletableFuture<java.util.List<Object>> getListAsync();
}
