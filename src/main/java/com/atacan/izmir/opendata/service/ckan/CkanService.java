package com.atacan.izmir.opendata.service.ckan;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Service interface for Izmir CKAN v3 Open Data Portal (acikveri.bizizmir.com). */
public interface CkanService {

  List<String> listPackages();

  List<String> listPackages(int limit, int offset);

  CompletableFuture<List<String>> listPackagesAsync(int limit, int offset);

  CkanPackageSearchResult searchPackages(String query, int rows, int start);

  CompletableFuture<CkanPackageSearchResult> searchPackagesAsync(String query, int rows, int start);

  CkanPackage getPackage(String idOrName);

  CompletableFuture<CkanPackage> getPackageAsync(String idOrName);

  CkanDatastoreResult searchDatastore(String resourceId, Map<String, Object> params);

  CompletableFuture<CkanDatastoreResult> searchDatastoreAsync(
      String resourceId, Map<String, Object> params);

  List<String> listOrganizations();

  default CkanQueryBuilder query(String resourceId) {
    return new CkanQueryBuilder(this, resourceId);
  }
}
