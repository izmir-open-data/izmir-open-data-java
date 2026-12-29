package com.atacan.izmir.opendata.service.ckan;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** Represents a CKAN dataset package metadata object. */
public record CkanPackage(
    String id,
    String name,
    String title,
    String notes,
    @JsonProperty("num_resources") Integer numResources,
    List<CkanResource> resources) {}
