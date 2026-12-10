package com.versionone.sdk.unit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;

public class StrTests {
	
	private void ConstructAndTest (DB expected, Object o)
	{
		DB.Str b = new DB.Str(o);
		Assertions.assertEquals(expected, b);
	}

	private void ConstructAndTest (DB expected, DB.Str o)
	{
		Assertions.assertEquals(expected, o);
	}

	private void ConstructAndTest(String expected, DB.Str str) {
		Assertions.assertEquals(expected, str.toString());
	}

	private void ConstructAndTest(String expected, String s) {
		DB.Str actual = new DB.Str(s);
		Assertions.assertEquals(expected, actual.toString());
	}
	
	@Test public void ObjectNull () {ConstructAndTest(DB.Null, null);}
	@Test public void ObjectDBNull () {ConstructAndTest(DB.Null, DB.Null);}
	@Test public void ObjectEmptyString () {ConstructAndTest(DB.Null, "");}
	@Test public void ObjectStrNull () {ConstructAndTest(DB.Null, new DB.Str());}
	@Test public void ObjectStrNotNull () {ConstructAndTest("bbb", new DB.Str("bbb"));}
	@Test public void ObjectString () {ConstructAndTest("aaa", "aaa");}
//	@Test public void ObjectINullable () {ConstructAndTest("ccc", new System.Data.SqlTypes.SqlString("ccc"));}
//	@Test public void ObjectINullableNull () {ConstructAndTest(DB.Null, new System.Data.SqlTypes.SqlString());}

	@Test public void IsNull ()
	{
		Assertions.assertTrue(new DB.Str().isNull(), "Null");
		Assertions.assertFalse(new DB.Str("ddd").isNull(), "Not Null");
	}

	@Test public void ToStringTest ()
	{
		Assertions.assertEquals("eee", new DB.Str("eee").toString(), "Not Null");
		Assertions.assertEquals("", new DB.Str().toString(), "Null");
	}

//	@Test public void ImplicitFromDBNull ()
//	{
//		DB.Str a = new DB.Str();
//		DB.Str b = DB.Null;
//		Assert.assertEquals(a, b);
//	}
//
//	@Test public void ImplicitFromString ()
//	{
//		DB.Str a = new DB.Str("fff");
//		DB.Str b = "fff";
//		Assert.assertEquals(a, b);
//	}
//
//	@Test public void ImplicitFromNullString ()
//	{
//		DB.Str a = new DB.Str();
//		DB.Str b = (string) null;
//		Assert.assertEquals(a, b);
//	}
//
//	@Test public void ImplicitFromEmptyString ()
//	{
//		DB.Str a = new DB.Str();
//		DB.Str b = string.Empty;
//		Assert.assertEquals(a, b);
//	}
//
//	@Test public void ImplicitToString ()
//	{
//		string b = new DB.Str("ggg");
//		Assert.assertEquals("ggg", b);
//	}
//
//	@Test public void ImplicitToStringNull ()
//	{
//		string b = new DB.Str();
//		Assert.assertEquals(string.Empty, b);
//	}

	@Test public void Equality ()
	{
		Assertions.assertTrue(new DB.Str("1").equals(new DB.Str("1")), "1 == 1");
		Assertions.assertFalse(new DB.Str("2").equals(new DB.Str("3")), "2 == 3");
		Assertions.assertTrue(new DB.Str().equals(new DB.Str()), "Null == Null");
		Assertions.assertFalse(new DB.Str("4").equals(new DB.Str()), "4 == Null");
		Assertions.assertFalse(new DB.Str().equals(new DB.Str("5")), "Null == 5");
	}

//	@Test public void Inequality ()
//	{
//		Assert.assertFalse(new DB.Str("6") != new DB.Str("6"), "6 != 6");
//		Assert.assertTrue(new DB.Str("7") != new DB.Str("8"), "7 != 8");
//		Assert.assertFalse(new DB.Str() != new DB.Str(), "Null != Null");
//		Assert.assertTrue(new DB.Str("9") != new DB.Str(), "9 != Null");
//		Assert.assertTrue(new DB.Str() != new DB.Str("10"), "Null != 10");
//	}

	@Test public void Trims ()
	{
		Assertions.assertEquals(new DB.Str("xyz"), new DB.Str("   xyz"), "Leading");
		Assertions.assertEquals(new DB.Str("xyz"), new DB.Str("xyz   "), "Trailing");
		Assertions.assertEquals(new DB.Str("xyz"), new DB.Str("   xyz   "), "Leading and Trailing");
		Assertions.assertEquals(new DB.Str(), new DB.Str("    "), "All Blank");
	}

}
