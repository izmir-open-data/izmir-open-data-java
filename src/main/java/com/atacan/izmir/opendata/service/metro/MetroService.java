package com.atacan.izmir.opendata.service.metro;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface MetroService {
    java.util.List<Object> getIstasyonList();
    CompletableFuture<java.util.List<Object>> getIstasyonListAsync();
}
