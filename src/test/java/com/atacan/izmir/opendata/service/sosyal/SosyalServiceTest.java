package com.atacan.izmir.opendata.service.sosyal;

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

class SosyalServiceTest {

  private MockWebServer mockWebServer;
  private SosyalService service;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
    service = new SosyalServiceImpl(apiClient);
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGetAileDayanismaMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAileDayanismaMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/ailedayanismamerkezleri", request.getPath());
  }

  @Test
  void testGetCocukGenclikMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getCocukGenclikMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/cocukvegenclikmerkezleri", request.getPath());
  }

  @Test
  void testGetCocukYuvalariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getCocukYuvalariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/cocukyuvalari", request.getPath());
  }

  @Test
  void testGetHuzurevleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getHuzurevleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/huzurevleri", request.getPath());
  }

  @Test
  void testGetToplumMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getToplumMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/toplummerkezleri", request.getPath());
  }

  @Test
  void testGetYetistirmeYurtlariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getYetistirmeYurtlariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/yetistirmeyurtlari", request.getPath());
  }
}
