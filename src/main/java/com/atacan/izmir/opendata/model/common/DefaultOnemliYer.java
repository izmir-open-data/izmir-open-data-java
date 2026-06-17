package com.atacan.izmir.opendata.model.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Common base record representing an important location (Önemli Yer) in Izmir Open Data APIs.
 */
public record DefaultOnemliYer(
    @JsonProperty("Id") Integer id,
    @JsonProperty("Adi") String adi,
    @JsonProperty("Aciklama") String aciklama,
    @JsonProperty("Boylam") Double boylam,
    @JsonProperty("Enlem") Double enlem,
    @JsonProperty("IlceId") Integer ilceId,
    @JsonProperty("IlceAdi") String ilceAdi,
    @JsonProperty("MahalleId") Integer mahalleId,
    @JsonProperty("MahalleAdi") String mahalleAdi,
    @JsonProperty("KapiNo") String kapiNo,
    @JsonProperty("Telefon") String telefon,
    @JsonProperty("Eposta") String eposta,
    @JsonProperty("WebAdresi") String webAdresi,
    @JsonProperty("ResimUrl") String resimUrl,
    @JsonProperty("YolTarifiKisa") String yolTarifiKisa
) {}
