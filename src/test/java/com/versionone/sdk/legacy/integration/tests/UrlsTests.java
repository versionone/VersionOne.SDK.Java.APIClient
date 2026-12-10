package com.versionone.sdk.legacy.integration.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.Urls;
import com.versionone.apiclient.interfaces.IUrls;

@Disabled
public class UrlsTests {

    private IUrls _defaultTarget;
    private static final String V1Url = APIClientLegacyIntegrationTestSuiteIT.getInstanceUrl().getV1Url();

    @BeforeEach
    public void setup() throws IOException {
        _defaultTarget = new Urls();
    }

    @Test
    public void testGetV1Url(){
        assertEquals(V1Url, _defaultTarget.getV1Url());
    }

    @Test
    public void testGetMetaUrl(){
        assertEquals(V1Url + "/meta.v1/", _defaultTarget.getMetaUrl());
    }

    @Test
    public void testGetDataUrl(){
        assertEquals(V1Url + "/rest-1.v1/", _defaultTarget.getDataUrl());
    }

    @Test
    public void testGetConfigUrl(){
        assertEquals(V1Url + "/config.v1/", _defaultTarget.getConfigUrl());
    }

    @Test
    @Disabled
    public void testGetProxyUrl(){
        assertEquals("https://myProxyServer:3128", _defaultTarget.getProxyUrl());
    }

}
