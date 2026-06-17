package com.atacan.izmir.opendata.service.iztek;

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

class IztekServiceTest {

    private MockWebServer mockWebServer;
    private IztekService service;

    @BeforeEach
    void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();
        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ApiClient apiClient = new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
        service = new IztekServiceImpl(apiClient);
    }

    @AfterEach
    void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    void testGetAskidaIzmirimKartIstatistik() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("{}").setResponseCode(200));

        // Call service method
        var result = service.getAskidaIzmirimKartIstatistik();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/iztek/askidaizmirimkart", request.getPath());
    }

}
