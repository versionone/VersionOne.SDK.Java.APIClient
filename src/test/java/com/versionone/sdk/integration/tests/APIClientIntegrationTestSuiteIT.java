package com.versionone.sdk.integration.tests;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.http.impl.client.HttpClientBuilder;
import org.junit.platform.suite.api.AfterSuite;
import org.junit.platform.suite.api.BeforeSuite;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.versionone.DB.DateTime;
import com.versionone.Oid;
import com.versionone.apiclient.Asset;
import com.versionone.apiclient.Services;
import com.versionone.apiclient.V1Connector;
import com.versionone.apiclient.interfaces.IAssetType;
import com.versionone.apiclient.interfaces.IAttributeDefinition;
import com.versionone.apiclient.interfaces.IServices;

@Suite

//NOTE: Add classes here to include in integration test run using Maven "verify" goal.
@SelectClasses({ 
	AttachmentsAndImages.class,	
	Configuration.class,
	Connector.class,
	CreateAssets.class,
	Localization.class,
	Operations.class,
	QueryAPI.class,	
	QueryAssets.class,
	UpdateAssets.class
	})

public class APIClientIntegrationTestSuiteIT {

	private static String _instanceUrl;
	private static V1Connector _connector;
	private static String _username;
	private static String _password;
	private static String _accessToken;
	private static IServices _services;
	private static Oid _projectId;
	
	@BeforeSuite
	public static void beforeRun() throws Exception {
		
		System.out.println("\n*** Beginning Integration Test Run ***\n");
		
		//With V1_INSTANCE_URL (or V1_URL) in the environment, every setting comes from environment
		//variables; otherwise from EnvFile.properties in the current directory. The two never mix,
		//so the file's credentials are never sent to an instance named only in the environment.
		Properties properties = new Properties();
		if (setting(properties, "V1_INSTANCE_URL", "V1_URL") == null) {
			try (FileReader reader = new FileReader("EnvFile.properties")) {
				properties.load(reader);
			} catch (IOException e) {
				System.out.println("EnvFile.properties not read: " + e.getMessage());
			}
		}
		_instanceUrl = setting(properties, "V1_INSTANCE_URL", "V1_URL");
		_username = setting(properties, "V1_USERNAME");
		_password = setting(properties, "V1_PASSWORD");
		_accessToken = setting(properties, "V1_ACCESS_TOKEN");

		System.out.println("INSTANCE URL: " + _instanceUrl);
		System.out.println("USERNAME: " + _username);
		System.out.println("PASSWORD: " + (_password == null ? "(not set)" : "(set)"));
		System.out.println("ACCESS TOKEN: " + (_accessToken == null ? "(not set)" : "(set)") + "\n");

		//Check that we have an instance URL.
		if (null == _instanceUrl) {
			String message = "No instance URL found. Ending integration test run.";
			System.out.println(message);
			throw new RuntimeException(message);
		}
		
		//Check that we have an access token.
		if (null == _accessToken) {
			String message = "No access token found. Ending integration test run.";
			System.out.println(message);
			throw new RuntimeException(message);
		}
		
		_connector = V1Connector.withInstanceUrl(_instanceUrl)
				.withUserAgentHeader("JavaSDKIntegrationTests", "1.0")
				.withAccessToken(_accessToken)
				.withHttpClient(httpClient())
				.build();

		//Create a new project for integration test assets.
		_services = new Services(_connector);
		Oid projectId = Oid.fromToken("Scope:0", _services.getMeta());
		IAssetType assetType = _services.getMeta().getAssetType("Scope");
		Asset newAsset = _services.createNew(assetType, projectId);
		IAttributeDefinition nameAttribute = assetType.getAttributeDefinition("Name");
		newAsset.setAttributeValue(nameAttribute, "Java SDK Integration Tests: " + DateTime.now());
		_services.save(newAsset);
		_projectId = newAsset.getOid().getMomentless();
	}
	
	/**
	 * An HTTP client that honours the JVM's proxy and TLS system properties
	 * (https.proxyHost, javax.net.ssl.trustStore, ...), for runs behind a proxy.
	 * Use it only with access-token connectors: withHttpClient replaces the
	 * builder that username/password and proxy credentials are set on.
	 */
	public static HttpClientBuilder httpClient() {
		return HttpClientBuilder.create().useSystemProperties();
	}

	/**
	 * Returns the first non-empty value among the named environment variables,
	 * else among the same names in the given properties.
	 */
	private static String setting(Properties properties, String... names) {
		for (String name : names) {
			String value = System.getenv(name);
			if (value != null && !value.isBlank()) {
				return value;
			}
		}
		for (String name : names) {
			String value = properties.getProperty(name);
			if (value != null && !value.isBlank()) {
				return value;
			}
		}
		return null;
	}

	@AfterSuite
	public static void afterRun() {
		System.out.println("\n*** Ending Integration Test Run ***\n");
	}

	public static String get_instanceUrl() {
		return _instanceUrl;
	}
	
	public static V1Connector get_connector() {
		return _connector;
	}
	
	public static String get_username() {
		return _username;
	}
	
	public static String get_password() {
		return _password;
	}
	
	public static String get_accessToken() {
		return _accessToken;
	}
	
	public static IServices get_services() {
		return _services;
	}

	public static Oid get_projectId() {
		return _projectId;
	}
}
