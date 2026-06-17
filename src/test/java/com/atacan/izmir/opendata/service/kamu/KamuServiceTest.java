package com.atacan.izmir.opendata.service.kamu;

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

class KamuServiceTest {

  private MockWebServer mockWebServer;
  private KamuService service;

  @BeforeEach
  void setUp() throws IOException {
    mockWebServer = new MockWebServer();
    mockWebServer.start();
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    ApiClient apiClient =
        new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
    service = new KamuServiceImpl(apiClient);
  }

  @AfterEach
  void tearDown() throws IOException {
    mockWebServer.shutdown();
  }

  @Test
  void testGetBankalarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getBankalarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/bankalar", request.getPath());
  }

  @Test
  void testGetBelediyelerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getBelediyelerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/belediyeler", request.getPath());
  }

  @Test
  void testGetBolgeMudurlukleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getBolgeMudurlukleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/bolgemudurlukleri", request.getPath());
  }

  @Test
  void testGetDefterdarliklarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getDefterdarliklarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/defterdarliklar", request.getPath());
  }

  @Test
  void testGetDerneklerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getDerneklerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/dernekler", request.getPath());
  }

  @Test
  void testGetEvlendirmeDaireleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getEvlendirmeDaireleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/evlendirmedaireleri", request.getPath());
  }

  @Test
  void testGetIlIlceMudurlukleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getIlIlceMudurlukleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/ilveilcemudurlukleri", request.getPath());
  }

  @Test
  void testGetItfaiyeGruplariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getItfaiyeGruplariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/itfaiyegruplari", request.getPath());
  }

  @Test
  void testGetKonsolosluklarList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getKonsolosluklarList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/konsolosluklar", request.getPath());
  }

  @Test
  void testGetMeslekOdalariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getMeslekOdalariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/meslekodalari", request.getPath());
  }

  @Test
  void testGetNoterlerList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getNoterlerList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/noterler", request.getPath());
  }

  @Test
  void testGetNufusMudurlukleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getNufusMudurlukleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/nufusmudurlukleri", request.getPath());
  }

  @Test
  void testGetPttList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getPttList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/ptt", request.getPath());
  }

  @Test
  void testGetTurizmDanismaList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getTurizmDanismaList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/turizmdanisma", request.getPath());
  }

  @Test
  void testGetVergiDaireleriList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getVergiDaireleriList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/vergidaireleri", request.getPath());
  }

  @Test
  void testGetMaskematikNoktalariList() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setBody(
                "{\"kayit_sayisi\": 0, \"sayfa_numarasi\": 0, \"sayfa_basina_kayit_sayisi\": 0, \"toplam_sayfa_sayisi\": 0, \"kayitlar\": []}")
            .setResponseCode(200));

    // Call service method
    var result = service.getMaskematikNoktalariList();
    assertNotNull(result);

    // Verify request
    RecordedRequest request = mockWebServer.takeRequest();
    assertEquals("GET", request.getMethod());
    assertEquals("/ibb/cbs/maskematiknoktalari", request.getPath());
  }
}
