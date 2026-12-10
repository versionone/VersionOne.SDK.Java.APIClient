package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;

public class RealTests {
	
	private void ConstructAndTest (DB expected, Object o)
	{
		DB.Real b = new DB.Real(o);
		Assertions.assertEquals(expected, b);
	}

	private void ConstructAndTest (float expected, DB.Real o)
	{
		Assertions.assertEquals(expected, o.getFloatValue(), 0);
	}

	private void ConstructAndTest(DB expected, DB.Real o)
	{
		Assertions.assertEquals(expected, o.getValue());
	}
	
	private void ConstructAndTest(float expected, float o) {
		DB.Real actual = new DB.Real(o);
		Assertions.assertEquals(expected, actual.getFloatValue(), 0);
	}
	
	private void ConstructAndTest(float expected, double d) {
		DB.Real actual = new DB.Real(d);
		Assertions.assertEquals(expected, actual.getFloatValue(), 0);	
	}
	
	private void ConstructAndTest(float expected, String s) {
		DB.Real actual = new DB.Real(s);
		Assertions.assertEquals(expected, actual.getFloatValue(), 0);		
	}

	@Test public void ObjectNull () {ConstructAndTest(DB.Null, (Object)null);}
	@Test public void ObjectEmptyString () {ConstructAndTest(DB.Null, "");}
	@Test public void ObjectDBNull () {ConstructAndTest(DB.Null, DB.Null);}
	@Test public void ObjectIntNull () {ConstructAndTest(DB.Null, new DB.Real());}
	@Test public void ObjectIntNotNull () {ConstructAndTest(18, new DB.Real(18));}
	@Test public void ObjectInt () {ConstructAndTest(19, 19);}
	@Test public void ObjectDouble () {ConstructAndTest(20, 20.0);}
	@Test public void ObjectString () {ConstructAndTest(21, "21");}
	//@Test public void ObjectINullable () {ConstructAndTest(22, new System.Data.SqlTypes.SqlInt32(22));}
	//@Test public void ObjectINullableNull () {ConstructAndTest(DB.Null, new System.Data.SqlTypes.SqlInt32());}

	@Test public void IsNull ()
	{
		Assertions.assertTrue(new DB.Real().isNull(), "Null");
		Assertions.assertFalse(new DB.Real(11).isNull(), "Not Null");
	}

	@Test public void ToInt32 ()
	{
		Assertions.assertEquals(12, new DB.Real(12).getFloatValue(), 0);
	}

	@Test 
	public void ToInt32Null ()
	{
		assertThrows(NullPointerException.class, () -> {
			@SuppressWarnings("unused")
			float i = new DB.Real().getFloatValue();
		});
	}

	@Test public void toStringTest ()
	{
		Assertions.assertEquals("13.0", new DB.Real(13).toString(), "Not Null");
		Assertions.assertEquals("", new DB.Real().toString(), "Null");
	}
	
	@Test public void Equality ()
	{
		Assertions.assertTrue(new DB.Real(1).equals(new DB.Real(1)), "1 == 1");
		Assertions.assertFalse(new DB.Real(2).equals(new DB.Real(3)), "2 == 3");
		Assertions.assertTrue(new DB.Real().equals(new DB.Real()), "Null == Null");
		Assertions.assertFalse(new DB.Real(4).equals(new DB.Real()), "4 == Null");
		Assertions.assertFalse(new DB.Real().equals(new DB.Real(5)), "Null == 5");
	}
}
