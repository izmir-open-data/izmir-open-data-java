package com.atacan.izmir.opendata.service.ckan;

import java.util.List;

/** Paginated result returned by CKAN package_search. */
public record CkanPackageSearchResult(int count, List<CkanPackage> results) {}
