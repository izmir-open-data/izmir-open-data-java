package com.atacan.izmir.opendata.service.iztek;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface IztekService {
    Object getAskidaIzmirimKartIstatistik();
    CompletableFuture<Object> getAskidaIzmirimKartIstatistikAsync();
}
