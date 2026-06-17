package com.atacan.izmir.opendata.service.izsu;

import com.atacan.izmir.opendata.model.common.*;
import java.util.concurrent.CompletableFuture;

public interface IzsuService {
    java.util.List<Object> getSuUretimiDagilimi();
    CompletableFuture<java.util.List<Object>> getSuUretimiDagilimiAsync();
    Object getGunlukSuUretimi();
    CompletableFuture<Object> getGunlukSuUretimiAsync();
    java.util.List<Object> getBarajDolulukOranlari();
    CompletableFuture<java.util.List<Object>> getBarajDolulukOranlariAsync();
    Object getHaftalikSuAnalizi();
    CompletableFuture<Object> getHaftalikSuAnaliziAsync();
    Object getBarajSuKaliteRaporlari();
    CompletableFuture<Object> getBarajSuKaliteRaporlariAsync();
    java.util.List<Object> getArizaKaynakliKesintiList();
    CompletableFuture<java.util.List<Object>> getArizaKaynakliKesintiListAsync();
    java.util.List<Object> getBarajVeKuyuList();
    CompletableFuture<java.util.List<Object>> getBarajVeKuyuListAsync();
    java.util.List<Object> getIzsuSubeList();
    CompletableFuture<java.util.List<Object>> getIzsuSubeListAsync();
    java.util.List<Object> getIzsuVezneList();
    CompletableFuture<java.util.List<Object>> getIzsuVezneListAsync();
}
