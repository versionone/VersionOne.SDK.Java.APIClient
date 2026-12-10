package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;

public class IntTests {

	private void ConstructAndTest (DB expected, Object o)
	{
		DB.Int b = new DB.Int(o);
		Assertions.assertEquals(expected, b);
	}

	private void ConstructAndTest (int expected, DB.Int o)
	{
		Assertions.assertEquals(expected, (Object)o.getValue());
	}
	
	private void ConstructAndTest(int expected, int o) {
		DB.Int actual = new DB.Int(o);
		Assertions.assertEquals(expected, actual.intValue());
	}
	
	private void ConstructAndTest(int expected, double d) {
		DB.Int actual = new DB.Int(d);
		Assertions.assertEquals(expected, actual.intValue());		
	}
	
	private void ConstructAndTest(int expected, String s) {
		DB.Int actual = new DB.Int(s);
		Assertions.assertEquals(expected, actual.intValue());		
	}

	@Test public void ObjectNull () {ConstructAndTest(DB.Null, null);}
	@Test public void ObjectEmptyString () {ConstructAndTest(DB.Null, "");}
	@Test public void ObjectDBNull () {ConstructAndTest(DB.Null, DB.Null);}
	@Test public void ObjectIntNull () {ConstructAndTest(DB.Null, new DB.Int());}
	@Test public void ObjectIntNotNull () {ConstructAndTest(18, new DB.Int(18));}
	@Test public void ObjectInt () {ConstructAndTest(19, 19);}
	@Test public void ObjectDouble () {ConstructAndTest(20, 20.0);}
	@Test public void ObjectString () {ConstructAndTest(21, "21");}
	//@Test public void ObjectINullable () {ConstructAndTest(22, new System.Data.SqlTypes.SqlInt32(22));}
	//@Test public void ObjectINullableNull () {ConstructAndTest(DB.Null, new System.Data.SqlTypes.SqlInt32());}

	@Test public void IsNull ()
	{
		Assertions.assertTrue(new DB.Int().isNull(), "Null");
		Assertions.assertFalse(new DB.Int(11).isNull(), "Not Null");
	}

	@Test public void ToInt32 ()
	{
		Assertions.assertEquals(12, new DB.Int(12).longValue());
	}

	@Test 
	public void ToInt32Null ()
	{
		assertThrows(NullPointerException.class, () -> {
			@SuppressWarnings("unused")
			int i = new DB.Int().intValue();
		});
	}

	@Test public void toStringTest ()
	{
		Assertions.assertEquals("13", new DB.Int(13).toString(), "Not Null");
		Assertions.assertEquals("", new DB.Int().toString(), "Null");
	}
	
	@Test public void Equality ()
	{
		Assertions.assertTrue(new DB.Int(1).equals(new DB.Int(1)), "1 == 1");
		Assertions.assertFalse(new DB.Int(2).equals(new DB.Int(3)), "2 == 3");
		Assertions.assertTrue(new DB.Int().equals(new DB.Int()), "Null == Null");
		Assertions.assertFalse(new DB.Int(4).equals(new DB.Int()), "4 == Null");
		Assertions.assertFalse(new DB.Int().equals(new DB.Int(5)), "Null == 5");
	}	
}
