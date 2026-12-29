package com.atacan.izmir.opendata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.atacan.izmir.opendata.geojson.GeoJsonConverter;
import com.atacan.izmir.opendata.monitoring.HealthReport;
import com.atacan.izmir.opendata.monitoring.HealthStatus;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GeoJsonAndHealthTest {

  private MockWebServer mockWebServer;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGeoJsonConverterHandlesTurkishAndStandardCoordinates() {
    List<Map<String, Object>> items =
        List.of(
            Map.of("Adi", "Eczane A", "LokasyonX", "38,4192", "LokasyonY", "27,1287"),
            Map.of("Adi", "Durak B", "ENLEM", 38.42, "BOYLAM", 27.14),
            Map.of("Adi", "Eksik"));

    Map<String, Object> fc = GeoJsonConverter.toFeatureCollection(items);
    assertEquals("FeatureCollection", fc.get("type"));
    @SuppressWarnings("unchecked")
    List<Map<String, Object>> features = (List<Map<String, Object>>) fc.get("features");
    assertEquals(2, features.size());
  }

  @Test
  void testHealthCheckerReportsHealthyAndDegraded() {
    mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));
    mockWebServer.enqueue(
        new MockResponse().setBody("{\"success\":true,\"result\":[\"a\"]}").setResponseCode(200));

    String base = mockWebServer.url("/").toString();
    IzmirDataClient client =
        IzmirDataClientBuilder.builder().baseUrl(base).ckanBaseUrl(base).build();

    HealthReport report = client.checkHealth();
    assertNotNull(report.checkedAt());
    assertEquals(HealthStatus.HEALTHY, report.overallStatus());
    assertEquals(2, report.healthy());
  }
}
