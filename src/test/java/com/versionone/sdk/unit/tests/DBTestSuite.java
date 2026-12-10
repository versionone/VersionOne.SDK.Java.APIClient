package com.versionone.sdk.unit.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
		DBNullTests.class,
		DBTests.class,
		DateTimeTests.class,
		BitTests.class,
		IntTests.class,
		StrTests.class,
		RealTests.class
		})

public class DBTestSuite {}
