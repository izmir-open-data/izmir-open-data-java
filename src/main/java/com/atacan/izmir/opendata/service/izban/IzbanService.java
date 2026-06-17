package com.atacan.izmir.opendata.service.izban;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface IzbanService {
    Object getIstasyonList();
    CompletableFuture<Object> getIstasyonListAsync();
}
