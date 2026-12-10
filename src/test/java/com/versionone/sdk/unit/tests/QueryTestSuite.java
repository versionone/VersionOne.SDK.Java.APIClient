package com.versionone.sdk.unit.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
@Suite
@SelectClasses({
		QueryURLBuilderTests.class,
		QueryFilterTests.class,
		PagingTests.class,
		})
public class QueryTestSuite {

}
