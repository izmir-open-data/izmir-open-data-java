package com.atacan.izmir.opendata.model.eshot;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Immutable record representing an ESHOT bus line.
 */
public record Hat(
    @JsonProperty("HatNo") 
    String hatNo,
    
    @JsonProperty("Adi") 
    String adi,
    
    @JsonProperty("Tarife") 
    String tarife
) {}
