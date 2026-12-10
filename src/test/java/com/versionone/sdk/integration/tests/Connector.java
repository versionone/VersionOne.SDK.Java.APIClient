package com.versionone.sdk.integration.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.net.MalformedURLException;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.versionone.Oid;
import com.versionone.apiclient.Services;
import com.versionone.apiclient.V1Connector;
import com.versionone.apiclient.exceptions.ConnectionException;
import com.versionone.apiclient.exceptions.V1Exception;
import com.versionone.apiclient.interfaces.IServices;


public class Connector {

	private static String _instanceUrl;
	private static String _username;
	private static String _password;
	private static String _accessToken;
	private static String _instanceUrlNTLM;
	private static Oid _projectId;

	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		System.out.println("Running connector integration tests...");
		_instanceUrl = APIClientIntegrationTestSuiteIT.get_instanceUrl();
		_username = APIClientIntegrationTestSuiteIT.get_username();
		_password = APIClientIntegrationTestSuiteIT.get_password();
		_accessToken = APIClientIntegrationTestSuiteIT.get_accessToken();
		_projectId = APIClientIntegrationTestSuiteIT.get_projectId();
	}
	
	@Test
	public void ConnectorWithUsernameAndPassword() throws MalformedURLException, V1Exception {
			Assumptions.assumeTrue(_username != null && _password != null, "V1_USERNAME and V1_PASSWORD not set");

			V1Connector connector = V1Connector.withInstanceUrl(_instanceUrl)
					.withUserAgentHeader("JavaSDKIntegrationTests", "1.0")
					.withUsernameAndPassword(_username, _password)
					.build();
			
			IServices services = new Services(connector);
			Oid oid = services.getLoggedIn();
			assertNotNull(oid);
	}

	@Test
	public void ConnectorWithAccessToken() throws Exception {
		
			V1Connector connector = V1Connector.withInstanceUrl(_instanceUrl)
					.withUserAgentHeader("JavaSDKIntegrationTests", "1.0")
					.withAccessToken(_accessToken)
					.withHttpClient(APIClientIntegrationTestSuiteIT.httpClient())
					.build();
			
			IServices services = new Services(connector);
			Oid oid = services.getLoggedIn();
			assertNotNull(oid);
	}

	@Test
	public void MultipleConnectorsWithAccesToken() throws V1Exception, MalformedURLException {
		V1Connector connector = V1Connector.withInstanceUrl(_instanceUrl)
				.withUserAgentHeader("JavaSDKIntegrationTests", "1.0")
				.withAccessToken(_accessToken)
					.withHttpClient(APIClientIntegrationTestSuiteIT.httpClient())
				.build();

		V1Connector badCredentialsConnector = V1Connector.withInstanceUrl(_instanceUrl)
				.withUserAgentHeader("JavaSDKIntegrationTests", "1.0")
				.withAccessToken("invalidAccessToken")
				.withHttpClient(APIClientIntegrationTestSuiteIT.httpClient())
				.build();

		IServices services = new Services(connector);
		Oid oid = services.getLoggedIn();
		assertNotNull(oid);

		try {
			services = new Services(badCredentialsConnector);
			oid = services.getLoggedIn();
		} catch (Exception e) {
			assertEquals(e.getClass(), ConnectionException.class);
		}
	}
}