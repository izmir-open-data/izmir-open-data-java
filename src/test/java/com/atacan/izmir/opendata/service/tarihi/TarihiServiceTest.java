package com.atacan.izmir.opendata.service.tarihi;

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

class TarihiServiceTest {

  private MockWebServer mockWebServer;
  private TarihiService service;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
    service = new TarihiServiceImpl(apiClient);
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGetAntikKentlerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAntikKentlerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/antikkentler", request.getPath());
  }

  @Test
  void testGetAntikKentYapilariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAntikKentYapilariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/antikkentyapilari", request.getPath());
  }

  @Test
  void testGetKoskVeKonaklarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getKoskVeKonaklarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/koskvekonaklar", request.getPath());
  }

  @Test
  void testGetKuleAnitHeykellerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getKuleAnitHeykellerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/kuleanitveheykeller", request.getPath());
  }

  @Test
  void testGetTarihiCarsiHanlarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTarihiCarsiHanlarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/tarihicarsivehanlar", request.getPath());
  }

  @Test
  void testGetTarihiSuYapilariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTarihiSuYapilariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/tarihisuyapilari", request.getPath());
  }

  @Test
  void testGetTarihiYapilarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTarihiYapilarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/tarihiyapilar", request.getPath());
  }
}
