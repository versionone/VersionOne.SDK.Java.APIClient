package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;
import com.versionone.apiclient.Rank;

public class RankTests {
	
    private static Rank rank(Object o) {
        return new Rank(o);
    }

    @Test
    public void compare() {
        Assertions.assertTrue(rank("5").compareTo(rank("5")) == 0);
        Assertions.assertTrue(rank("5").compareTo(rank("4")) > 0);
        Assertions.assertTrue(rank("5").compareTo(rank("6")) < 0);
        Assertions.assertEquals(rank("5"), rank("5"));
        Assertions.assertFalse(rank("5").equals(rank("4")));
        Assertions.assertFalse(rank("5").equals(rank("6")));
    }

    @Test
    public void transientDontCompare1() {
		assertThrows(IllegalArgumentException.class, () ->
			rank("5+").compareTo(rank("5-")));
	}

    @Test
    public void transientDontCompare2() {
		assertThrows(IllegalArgumentException.class, () ->
			rank("5+").compareTo(rank("5")));
	}

    @Test
    public void transientDontCompare3() {
		assertThrows(IllegalArgumentException.class, () ->
			rank("5").compareTo(rank("5+")));
	}

    @Test
    public void constructor() {
        final Rank expected = rank("5");

        Assertions.assertEquals(expected, rank(5));
        Assertions.assertEquals(expected, rank(expected));
        Assertions.assertEquals(rank(Integer.MAX_VALUE), rank(DB.Null));
        Assertions.assertEquals(rank(Integer.MAX_VALUE), rank(null));
        Assertions.assertFalse(expected.equals(new DB.Int()));
    }

    @Test
    public void toStringTest() {
        Assertions.assertEquals("5", rank(5).toString());
        Assertions.assertEquals("5+", rank(5).after().toString());
        Assertions.assertEquals("5-", rank(5).before().toString());
    }

    @Test
    public void offsetTest() {
        Assertions.assertTrue(rank("5+").isAfter());
        Assertions.assertFalse(rank("5+").isBefore());
        Assertions.assertFalse(rank("5-").isAfter());
        Assertions.assertTrue(rank("5-").isBefore());
        Assertions.assertFalse(rank("5").isAfter());
        Assertions.assertFalse(rank("5").isBefore());
    }
}
