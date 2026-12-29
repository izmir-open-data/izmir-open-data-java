package com.atacan.izmir.opendata.service.ckan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.atacan.izmir.opendata.IzmirDataClient;
import com.atacan.izmir.opendata.IzmirDataClientBuilder;
import com.atacan.izmir.opendata.exception.IzmirApiException;
import java.io.IOException;
import java.util.List;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CkanServiceTest {

  private MockWebServer mockWebServer;
  private IzmirDataClient client;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    String base = mockWebServer.url("/").toString();
    client = IzmirDataClientBuilder.builder().baseUrl(base).ckanBaseUrl(base).build();
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testListAndSearchPackages() throws Exception {
    mockWebServer.enqueue(
        new MockResponse().setBody("{\"success\":true,\"result\":[\"otopark\",\"eshot\"]}"));
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"success\":true,\"result\":{\"count\":1,\"results\":[{\"id\":\"1\","
                    + "\"name\":\"otopark\",\"title\":\"Otoparklar\",\"num_resources\":2}]}}"));

    List<String> list = client.ckan().listPackages(10, 0);
    assertEquals(List.of("otopark", "eshot"), list);

    CkanPackageSearchResult search = client.ckan().searchPackages("otopark", 5, 0);
    assertEquals(1, search.count());
    assertEquals("otopark", search.results().get(0).name());

    RecordedRequest req1 = mockWebServer.takeRequest();
    assertTrue(req1.getPath().startsWith("/package_list?"));
  }

  @Test
  void testQueryBuilderExecutesDatastoreSearch() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"success\":true,\"result\":{\"resource_id\":\"res-1\",\"total\":1,"
                    + "\"limit\":20,\"offset\":0,\"records\":[{\"ILCE\":\"KONAK\"}]}}"));

    CkanDatastoreResult result =
        client
            .ckan()
            .query("res-1")
            .where("ILCE", "KONAK")
            .sort("_id", "asc")
            .page(1, 20)
            .execute();

    assertNotNull(result);
    assertEquals("res-1", result.resourceId());
    assertEquals("KONAK", result.records().get(0).get("ILCE"));

    RecordedRequest req = mockWebServer.takeRequest();
    assertTrue(req.getPath().contains("resource_id=res-1"));
    assertTrue(req.getPath().contains("filters="));
  }

  @Test
  void testCkanErrorEnvelopeThrowsApiException() {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody("{\"success\":false,\"error\":{\"message\":\"Not found\"}}")
            .setResponseCode(200));

    assertThrows(IzmirApiException.class, () -> client.ckan().getPackage("missing"));
  }
}
