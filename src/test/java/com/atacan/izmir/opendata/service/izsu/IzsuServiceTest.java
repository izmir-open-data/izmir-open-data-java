package com.atacan.izmir.opendata.service.izsu;

import com.atacan.izmir.opendata.client.ApiClient;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

class IzsuServiceTest {

    private MockWebServer mockWebServer;
    private IzsuService service;

    @BeforeEach
    void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();
        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ApiClient apiClient = new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
        service = new IzsuServiceImpl(apiClient);
    }

    @AfterEach
    void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    void testGetSuUretimiDagilimi() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getSuUretimiDagilimi();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/suuretiminindagilimi", request.getPath());
    }

    @Test
    void testGetGunlukSuUretimi() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("{}").setResponseCode(200));

        // Call service method
        var result = service.getGunlukSuUretimi();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/gunluksuuretimi", request.getPath());
    }

    @Test
    void testGetBarajDolulukOranlari() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getBarajDolulukOranlari();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/barajdurum", request.getPath());
    }

    @Test
    void testGetHaftalikSuAnalizi() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("{}").setResponseCode(200));

        // Call service method
        var result = service.getHaftalikSuAnalizi();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/haftaliksuanalizleri", request.getPath());
    }

    @Test
    void testGetBarajSuKaliteRaporlari() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("{}").setResponseCode(200));

        // Call service method
        var result = service.getBarajSuKaliteRaporlari();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/barajsukaliteraporlari", request.getPath());
    }

    @Test
    void testGetArizaKaynakliKesintiList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getArizaKaynakliKesintiList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/arizakaynaklisukesintileri", request.getPath());
    }

    @Test
    void testGetBarajVeKuyuList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getBarajVeKuyuList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/barajvekuyular", request.getPath());
    }

    @Test
    void testGetIzsuSubeList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getIzsuSubeList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/subeler", request.getPath());
    }

    @Test
    void testGetIzsuVezneList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getIzsuVezneList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/izsu/vezneler", request.getPath());
    }

}
