package com.versionone.sdk.unit.tests;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import com.versionone.apiclient.Services;
import com.versionone.apiclient.V1Connector;
import com.versionone.apiclient.interfaces.IAssetType;
import com.versionone.apiclient.interfaces.IServices;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.BeforeAll;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;

public class ServicesConstructorWhenPreLoadMetaIsTrue {

    private static IServices SUT;
    private static IAssetType AssetTypeType;
    private static IAssetType PrimaryRelationType;

    @RegisterExtension
    static WireMockExtension wireMockRule = WireMockExtension.newInstance()
            .options(wireMockConfig().port(8282))
            // stubs are registered once in @BeforeAll and the request counts span all tests
            .resetOnEachTest(false)
            .build();

    @BeforeAll
    public static void setUp() throws Exception {
        wireMockRule.stubFor(get(urlEqualTo("/meta.v1/"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withBody(MetaSamplePayload.FullSubset)));
        V1Connector connector = V1Connector.withInstanceUrl("http://localhost:8282")
                .withUserAgentHeader("ServicesConstructorTester", "0.0")
                .withUsernameAndPassword("admin", "admin")
                .build();
        SUT = new Services(connector, true);

        AssetTypeType = SUT.getMeta().getAssetType("AssetType");
        PrimaryRelationType = SUT.getMeta().getAssetType("PrimaryRelation");
    }

    @Test
    public void itShouldCallFullMetaRoute() {
        wireMockRule.verify(1, getRequestedFor(urlEqualTo("/meta.v1/")));
    }

    @Test
    public void itShouldLetMeGetTheAssetTypeType() {
        Assertions.assertNotNull(AssetTypeType);
    }

    @Test
    public void itShouldNotAccessTheAssetTypeRoute() {
        wireMockRule.verify(0, getRequestedFor(urlEqualTo("/meta.v1/AssetType")));
    }

    @Test
    public void itShouldLetMeGetThePrimaryRelationType() {
        Assertions.assertNotNull(PrimaryRelationType);
    }

    @Test
    public void itShouldNotAccessThePrimaryRelationRoute() {
        wireMockRule.verify(0, getRequestedFor(urlEqualTo("/meta.v1/PrimaryRelation")));
    }
}
