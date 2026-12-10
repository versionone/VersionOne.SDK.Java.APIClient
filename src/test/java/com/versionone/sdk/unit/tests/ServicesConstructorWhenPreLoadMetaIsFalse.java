package com.versionone.sdk.unit.tests;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import com.versionone.apiclient.Services;
import com.versionone.apiclient.V1Connector;
import com.versionone.apiclient.interfaces.IAssetType;
import com.versionone.apiclient.interfaces.IServices;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.BeforeEach;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class ServicesConstructorWhenPreLoadMetaIsFalse {

    private IServices SUT;
    private IAssetType AssetTypeType;
    private IAssetType PrimaryRelationType;

    @RegisterExtension
    static WireMockExtension wireMockRule = WireMockExtension.newInstance()
            .options(wireMockConfig().port(8282))
            .build();

    @BeforeEach
    public void setUp() throws Exception {
        wireMockRule.stubFor(get(urlEqualTo("/meta.v1/AssetType"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withBody(MetaSamplePayload.AssetTypeType)));
        wireMockRule.stubFor(get(urlEqualTo("/meta.v1/PrimaryRelation"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withBody(MetaSamplePayload.PrimaryRelationType)));
        V1Connector connector = V1Connector.withInstanceUrl("http://127.0.0.1:8282")
                .withUserAgentHeader("ServicesConstructorTester", "0.0")
                .withUsernameAndPassword("admin", "admin")
                .build();
        SUT = new Services(connector, false);

        AssetTypeType = SUT.getMeta().getAssetType("AssetType");
        PrimaryRelationType = SUT.getMeta().getAssetType("PrimaryRelation");
    }

    @Test
    public void itShouldNotCallFullMetaRoute() {
        wireMockRule.verify(0, getRequestedFor(urlEqualTo("/meta.v1/")));
    }

    @Test
    public void itShouldLetMeGetTheAssetTypeType() {
        Assertions.assertNotNull(AssetTypeType);
    }

    @Test
    public void itShouldAccessTheAssetTypeRoute() {
        wireMockRule.verify(1, getRequestedFor(urlEqualTo("/meta.v1/AssetType")));
    }

    @Test
    public void itShouldLetMeGetThePrimaryRelationType() {
        Assertions.assertNotNull(PrimaryRelationType);
    }

    @Test
    public void itShouldAccessThePrimaryRelationRoute() {
        wireMockRule.verify(1, getRequestedFor(urlEqualTo("/meta.v1/PrimaryRelation")));
    }
}
