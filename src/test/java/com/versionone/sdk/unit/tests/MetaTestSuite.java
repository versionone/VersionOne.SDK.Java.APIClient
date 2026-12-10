package com.versionone.sdk.unit.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
		AssetTypeTests.class,
		AttributeDefinitionTests.class,
		MetaModelTests.class,
		OperationTests.class
		})
public class MetaTestSuite {

}
