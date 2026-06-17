package com.atacan.izmir.opendata.service.tren;

import static org.junit.jupiter.api.Assertions.*;

import com.atacan.izmir.opendata.client.ApiClient;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TrenServiceTest {

  private MockWebServer mockWebServer;
  private TrenService service;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
    service = new TrenServiceImpl(apiClient);
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGetTrenGarlariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTrenGarlariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/trengarlari", request.getPath());
  }

  @Test
  void testGetHavaalaniList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getHavaalaniList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/havaalani", request.getPath());
  }

  @Test
  void testGetOtobusTerminalleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getOtobusTerminalleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/otobusterminalleri", request.getPath());
  }

  @Test
  void testGetAracMuayeneIstasyonlariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAracMuayeneIstasyonlariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/aracmuayeneistasyonlari", request.getPath());
  }
}
