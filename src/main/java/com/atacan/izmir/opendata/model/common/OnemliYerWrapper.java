package com.atacan.izmir.opendata.model.common;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Generic wrapper for paginated endpoints in Izmir Open Data APIs.
 * @param <T> The type of the records inside the wrapper.
 */
public record OnemliYerWrapper<T>(
    @JsonProperty("kayit_sayisi") 
    int kayitSayisi,
    
    @JsonProperty("sayfa_numarasi") 
    int sayfaNumarasi,
    
    @JsonAlias({"sayfa_basina_kayit_sayisi", "sayfadaki_kayitsayisi"}) 
    @JsonProperty("sayfa_basina_kayit_sayisi") 
    int sayfaBasinaKayitSayisi,
    
    @JsonProperty("toplam_sayfa_sayisi") 
    int toplamSayfaSayisi,
    
    @JsonAlias({"kayitlar", "onemliyer"}) 
    @JsonProperty("kayitlar") 
    List<T> kayitlar
) {}
