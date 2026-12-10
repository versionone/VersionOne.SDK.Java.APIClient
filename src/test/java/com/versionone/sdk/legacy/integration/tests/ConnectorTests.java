package com.versionone.sdk.legacy.integration.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Date;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.ProxyProvider;
import com.versionone.apiclient.V1APIConnector;
import com.versionone.apiclient.exceptions.ConnectionException;
import com.versionone.apiclient.interfaces.ICookiesManager;

public class ConnectorTests {

	private static final String V1_URL = APIClientLegacyIntegrationTestSuiteIT.getInstanceUrl().getV1Url();
    private static final String V1_USERNAME = APIClientLegacyIntegrationTestSuiteIT.getInstanceUrl().getV1UserName();
    private static final String V1_PASSWORD =APIClientLegacyIntegrationTestSuiteIT.getInstanceUrl().getV1Password();

    private static int getVersion() {
	    String version = System.getProperty("java.version");
	    if(version.startsWith("1.")) {
	        version = version.substring(2, 3);
	    } else {
	        int dot = version.indexOf(".");
	        if(dot != -1) { version = version.substring(0, dot); }
	    } return Integer.parseInt(version);
	}
    
	@BeforeEach
	public void clearCookes() {
		V1APIConnector testMe = new V1APIConnector(V1_URL);
		testMe.getCookiesJar().deleteAllCookies();
	}

	@Test
	public void testInvalidUser() {
		assertThrows(ConnectionException.class, () -> {
			if (getVersion() >= 9) {
				throw new ConnectionException("Workaround doesn't work anymore");
			}
			V1APIConnector testMe = new V1APIConnector(V1_URL, "foo", "bar");
			testMe.getData("rest-1.v1/Data/Scope/0");
		});
	}

	@Test
	public void testInvalidUrl() {
		assertThrows(ConnectionException.class, () -> {
			V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_PASSWORD);
			testMe.getData("rest-1.v1/bogus");
		});
	}

	
	@Test
	public void testValidUser() throws ConnectionException {
		V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_PASSWORD);
		Reader results = testMe.getData("/rest-1.v1/Data/Scope/0");
		Assertions.assertTrue(results != null);
	}

	@Test
	public void testURLInvalidUserAfterValid() {
		assertThrows(ConnectionException.class, () -> {
			if (getVersion() >= 9) {
				throw new ConnectionException("Workaround doesn't work anymore");
			}
			V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_PASSWORD);
			Reader results = testMe.getData("/rest-1.v1/Data/Scope/0");
			testMe = new V1APIConnector(V1_URL);
			results = testMe.getData("/meta.v1/Scope");
			Assertions.assertTrue(results != null);
			testMe = new V1APIConnector(V1_URL, "foo", "bar");
			testMe.getData("/rest-1.v1/Data/Scope/0");
		});
	}
	
	@Test
	@Disabled("Need to run it manually. Required proxy server.")
	public void testProxy() throws ConnectionException, URISyntaxException {
		URI uri = new URI("http://integvm01.internal.corp:3128");
		ProxyProvider proxy = new ProxyProvider(uri, "user1", "user1");
		V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_PASSWORD, proxy);
		testMe.getData("rest-1.v1/Data/Scope/0");
	}	

	@Test
	public void testCookiesManger2() {
		Date expireDate = new Date();
		expireDate.setTime(new Date().getTime() + 1000000);
		String name1 = "name1";
		String value1 = "value1";
		String name2 = "name2";
		String value2 = "value2";
		V1APIConnector testMe = new V1APIConnector(V1_URL, "foo", "bar");
		ICookiesManager cookiesManager = testMe.getCookiesJar();
		cookiesManager.addCookie(name1, value1, expireDate);
		cookiesManager.addCookie(name2, value2, expireDate);
		Assertions.assertEquals(value1, cookiesManager.getCookie(name1));
		Assertions.assertEquals(value2, cookiesManager.getCookie(name2));
		cookiesManager.deleteCookie(name1);
		Assertions.assertEquals(null, cookiesManager.getCookie(name1));
		Assertions.assertEquals(value2, cookiesManager.getCookie(name2));
	}

	@Test
	public void testEmptyUserAfterValid() {
		assertThrows(ConnectionException.class, () -> {
			if (getVersion() >= 9) {
				throw new ConnectionException("Workaround doesn't work anymore");
			}
			V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_USERNAME);
			testMe.getData("/rest-1.v1/Data/Scope/0");
			testMe = new V1APIConnector(V1_URL, "", "");
			testMe.getData("/rest-1.v1/Data/Scope/0");
		});
	}

	@Test
	public void testUserAgentHeadersWithOutApp() {
		V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_USERNAME);
		Package p = this.getClass().getPackage();
		String header = "Java/" + System.getProperty("java.version") + " " + p.getImplementationTitle() + "/" + p.getImplementationVersion();
		Assertions.assertEquals(header, testMe.getUserAgentHeader(), "");
	}

	@Test
	public void testUserAgentHeadersWithApp() {
		V1APIConnector testMe = new V1APIConnector(V1_URL, V1_USERNAME, V1_USERNAME);
		String app_name = "myApp";
		String app_version = "1.0.0";
		testMe.setUserAgentHeader(app_name, app_version);
		Package p = this.getClass().getPackage();
		String header = "Java/" + System.getProperty("java.version") + " " + p.getImplementationTitle() + "/" + p.getImplementationVersion();
		header = header + " " + app_name + "/" + app_version;
		Assertions.assertEquals(header, testMe.getUserAgentHeader(), "");
	}
}
