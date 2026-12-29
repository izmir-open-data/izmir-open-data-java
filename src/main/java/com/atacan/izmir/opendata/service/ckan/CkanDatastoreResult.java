package com.atacan.izmir.opendata.service.ckan;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/** Result returned by CKAN datastore_search. */
public record CkanDatastoreResult(
    @JsonProperty("resource_id") String resourceId,
    int total,
    int limit,
    Integer offset,
    List<Map<String, Object>> records) {}
