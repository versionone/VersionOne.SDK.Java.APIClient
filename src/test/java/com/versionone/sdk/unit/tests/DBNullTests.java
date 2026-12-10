package com.versionone.sdk.unit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;


public class DBNullTests {
	
	@Test
	public void SameAsDBNullValue ()
	{
		Assertions.assertSame(DB.Null, DB.Null);
	}

	@Test
	public void SameHashCode ()
	{
		Assertions.assertEquals(DB.Null.hashCode(), DB.Null.hashCode());
	}

	@Test
	public void Equality()
	{
		Assertions.assertTrue(DB.Null.equals(null));
		Assertions.assertTrue(DB.Null.equals(DB.Null));
	}

	@Test
	public void GetValue() {
		Assertions.assertEquals(null, DB.Null.getValue());
		Assertions.assertNull(DB.Null.getValue());
	}
	
	@Test
	public void String() {
		Assertions.assertEquals("", DB.Null.toString());
	}
}
