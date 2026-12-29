package com.atacan.izmir.opendata.service.ckan;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Fluent query builder for CKAN Datastore resources. */
public class CkanQueryBuilder {

  private final CkanService service;
  private final String resourceId;
  private final Map<String, Object> filters = new LinkedHashMap<>();
  private String searchQuery;
  private int limit = 100;
  private int offset = 0;
  private String sortOrder;
  private List<String> fields;

  public CkanQueryBuilder(CkanService service, String resourceId) {
    this.service = service;
    this.resourceId = resourceId;
  }

  public CkanQueryBuilder where(String field, Object value) {
    this.filters.put(field, value);
    return this;
  }

  public CkanQueryBuilder search(String query) {
    this.searchQuery = query;
    return this;
  }

  public CkanQueryBuilder limit(int count) {
    this.limit = Math.max(1, count);
    return this;
  }

  public CkanQueryBuilder offset(int startIndex) {
    this.offset = Math.max(0, startIndex);
    return this;
  }

  public CkanQueryBuilder page(int pageNumber, int pageSize) {
    int safePage = Math.max(1, pageNumber);
    this.limit = Math.max(1, pageSize);
    this.offset = (safePage - 1) * this.limit;
    return this;
  }

  public CkanQueryBuilder sort(String field, String direction) {
    this.sortOrder = field + " " + direction;
    return this;
  }

  public CkanQueryBuilder fields(List<String> fields) {
    this.fields = fields;
    return this;
  }

  public Map<String, Object> toParams() {
    Map<String, Object> params = new LinkedHashMap<>();
    params.put("limit", limit);
    params.put("offset", offset);
    if (searchQuery != null && !searchQuery.isBlank()) {
      params.put("q", searchQuery);
    }
    if (!filters.isEmpty()) {
      params.put("filters", filters);
    }
    if (sortOrder != null && !sortOrder.isBlank()) {
      params.put("sort", sortOrder);
    }
    if (fields != null && !fields.isEmpty()) {
      params.put("fields", String.join(",", fields));
    }
    return params;
  }

  public CkanDatastoreResult execute() {
    return service.searchDatastore(resourceId, toParams());
  }

  public CompletableFuture<CkanDatastoreResult> executeAsync() {
    return service.searchDatastoreAsync(resourceId, toParams());
  }
}
