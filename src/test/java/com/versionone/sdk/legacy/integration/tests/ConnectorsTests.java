package com.versionone.sdk.legacy.integration.tests;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.net.URISyntaxException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.Connectors;
import com.versionone.apiclient.V1APIConnector;
import com.versionone.apiclient.interfaces.IConnectors;
import com.versionone.apiclient.interfaces.ICredentials;
import com.versionone.apiclient.interfaces.IUrls;

public class ConnectorsTests {

    private IConnectors _defaultTarget;
    private IConnectors _nonDefaultTarget;

    @BeforeEach
    public void SetUp() throws Exception {
        _defaultTarget = new Connectors();

        IUrls urls = new IUrls() {
            public String getV1Url() {
                return "http://google.com/";
            }

            public String getMetaUrl() {
                return "/blah1.1/";
            }

            public String getDataUrl() {
                return "jehosaphat55.3/";
            }

            public String getProxyUrl() {
                return "http://192.168.100.1:9090/";
            }

            public String getConfigUrl() {
                return "noConfig.1/";
            }
        };

        ICredentials credentials = new ICredentials() {
            public String getV1UserName() {
                return "BigPapa";
            }

            public String getV1Password() {
                return "Jimmy123";
            }

            public String getProxyUserName() {
                return "Administrator";
            }

            public String getProxyPassword() {
                return "123456";
            }
        };

        _nonDefaultTarget = new Connectors(urls, credentials);

    }

    @Test
    public void GetDataConnectorTest(){
        V1APIConnector connector = _defaultTarget.getDataConnector();
        assertNotNull(connector);
        connector = _nonDefaultTarget.getDataConnector();
        assertNotNull(connector);
    }

    @Test
    public void GetMetaConnectorTest(){
        V1APIConnector connector = _defaultTarget.getMetaConnector();
        assertNotNull(connector);
        connector = _nonDefaultTarget.getMetaConnector();
        assertNotNull(connector);
    }

    @Test
    public void GetConfigConnectorTest() throws URISyntaxException {
        V1APIConnector connector = _defaultTarget.getConfigConnector();
        assertNotNull(connector);
        connector = _nonDefaultTarget.getConfigConnector();
        assertNotNull(connector);
        connector = _defaultTarget.getConfigConnectorWithProxy();
        assertNotNull(connector);
    }

    @SuppressWarnings("unused")
	@Test
    public void InvalidArgumentExceptionTest() throws Exception {
		assertThrows(IllegalArgumentException.class, () -> {
			IConnectors connectors = new Connectors(null, null);
		});
	}



}
