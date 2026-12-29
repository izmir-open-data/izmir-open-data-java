package com.atacan.izmir.opendata.service.ckan;

import com.atacan.izmir.opendata.client.ApiClient;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Default implementation of CkanService backed by ApiClient. */
public class CkanServiceImpl implements CkanService {

  private final ApiClient apiClient;

  public CkanServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public List<String> listPackages() {
    return apiClient.getCkan("package_list", Map.of(), new TypeReference<>() {});
  }

  @Override
  public List<String> listPackages(int limit, int offset) {
    return apiClient.getCkan(
        "package_list", Map.of("limit", limit, "offset", offset), new TypeReference<>() {});
  }

  @Override
  public CompletableFuture<List<String>> listPackagesAsync(int limit, int offset) {
    return apiClient.getCkanAsync(
        "package_list", Map.of("limit", limit, "offset", offset), new TypeReference<>() {});
  }

  @Override
  public CkanPackageSearchResult searchPackages(String query, int rows, int start) {
    Map<String, Object> params = new LinkedHashMap<>();
    if (query != null && !query.isBlank()) {
      params.put("q", query);
    }
    params.put("rows", rows);
    params.put("start", start);
    return apiClient.getCkan("package_search", params, new TypeReference<>() {});
  }

  @Override
  public CompletableFuture<CkanPackageSearchResult> searchPackagesAsync(
      String query, int rows, int start) {
    Map<String, Object> params = new LinkedHashMap<>();
    if (query != null && !query.isBlank()) {
      params.put("q", query);
    }
    params.put("rows", rows);
    params.put("start", start);
    return apiClient.getCkanAsync("package_search", params, new TypeReference<>() {});
  }

  @Override
  public CkanPackage getPackage(String idOrName) {
    return apiClient.getCkan("package_show", Map.of("id", idOrName), new TypeReference<>() {});
  }

  @Override
  public CompletableFuture<CkanPackage> getPackageAsync(String idOrName) {
    return apiClient.getCkanAsync("package_show", Map.of("id", idOrName), new TypeReference<>() {});
  }

  @Override
  public CkanDatastoreResult searchDatastore(String resourceId, Map<String, Object> params) {
    Map<String, Object> allParams = new LinkedHashMap<>();
    allParams.put("resource_id", resourceId);
    if (params != null) {
      allParams.putAll(params);
    }
    return apiClient.getCkan("datastore_search", allParams, new TypeReference<>() {});
  }

  @Override
  public CompletableFuture<CkanDatastoreResult> searchDatastoreAsync(
      String resourceId, Map<String, Object> params) {
    Map<String, Object> allParams = new LinkedHashMap<>();
    allParams.put("resource_id", resourceId);
    if (params != null) {
      allParams.putAll(params);
    }
    return apiClient.getCkanAsync("datastore_search", allParams, new TypeReference<>() {});
  }

  @Override
  public List<String> listOrganizations() {
    return apiClient.getCkan("organization_list", Map.of(), new TypeReference<>() {});
  }
}
