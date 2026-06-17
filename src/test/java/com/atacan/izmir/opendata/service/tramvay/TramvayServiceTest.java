package com.atacan.izmir.opendata.service.tramvay;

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

class TramvayServiceTest {

    private MockWebServer mockWebServer;
    private TramvayService service;

    @BeforeEach
    void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();
        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ApiClient apiClient = new ApiClient(new OkHttpClient(), mapper, mockWebServer.url("/").toString());
        service = new TramvayServiceImpl(apiClient);
    }

    @AfterEach
    void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    void testGetHatList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getHatList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/tramvay/hatlar", request.getPath());
    }

    @Test
    void testGetSeferList() throws Exception {
        mockWebServer.enqueue(new MockResponse().setBody("[]").setResponseCode(200));

        // Call service method
        var result = service.getSeferList();
        assertNotNull(result);

        // Verify request
        RecordedRequest request = mockWebServer.takeRequest();
        assertEquals("GET", request.getMethod());
        assertEquals("/tramvay/seferler", request.getPath());
    }

}
