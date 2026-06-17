package com.atacan.izmir.opendata.service.eshot;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.model.common.*;

public class EshotServiceImpl implements EshotService {

  private final ApiClient apiClient;

  public EshotServiceImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }
}
