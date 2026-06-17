package com.atacan.izmir.opendata.service.saglik;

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

class SaglikServiceTest {

  private MockWebServer mockWebServer;
  private SaglikService service;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
    service = new SaglikServiceImpl(apiClient);
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGetAcilYardimIstasyonlariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAcilYardimIstasyonlariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/acilyardimistasyonu", request.getPath());
  }

  @Test
  void testGetAileSagligiMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAileSagligiMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/ailesagligimerkezleri", request.getPath());
  }

  @Test
  void testGetAgizDisSagligiMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAgizDisSagligiMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/agizvedissagligimerkezleri", request.getPath());
  }

  @Test
  void testGetAnaCocukSagligiMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getAnaCocukSagligiMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/anacocuksagligimerkezleri", request.getPath());
  }

  @Test
  void testGetDalMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getDalMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/dalmerkezleri", request.getPath());
  }

  @Test
  void testGetHastanelerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getHastanelerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/hastaneler", request.getPath());
  }

  @Test
  void testGetKanMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getKanMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/kanmerkezleri", request.getPath());
  }

  @Test
  void testGetLaboratuvarlarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getLaboratuvarlarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/laboratuvarlar", request.getPath());
  }

  @Test
  void testGetPolikliniklerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getPolikliniklerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/poliklinikler", request.getPath());
  }

  @Test
  void testGetTipMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTipMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/tipmerkezleri", request.getPath());
  }

  @Test
  void testGetToplumSagligiMerkezleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getToplumSagligiMerkezleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/toplumsagligimerkezleri", request.getPath());
  }

  @Test
  void testGetVeremSavasDispanserleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getVeremSavasDispanserleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/veremsavasdispanserleri", request.getPath());
  }

  @Test
  void testGetVeterinerliklerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getVeterinerliklerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/veterinerlikler", request.getPath());
  }
}
