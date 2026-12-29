package com.atacan.izmir.opendata.service.ckan;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Represents a downloadable or queryable resource inside a CKAN dataset package. */
public record CkanResource(
    String id,
    @JsonProperty("package_id") String packageId,
    String name,
    String description,
    String format,
    String url,
    @JsonProperty("datastore_active") Boolean datastoreActive,
    Long size) {}
