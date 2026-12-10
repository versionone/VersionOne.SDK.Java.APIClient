package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.versionone.utils.V1Util;

import org.junit.jupiter.api.Test;

public class StringUtilityTests {

    @Test
    public void IsNullOrEmptyTest(){
        assertTrue(V1Util.isNullOrEmpty(null));
        assertTrue(V1Util.isNullOrEmpty(""));
        assertFalse(V1Util.isNullOrEmpty("This is a string."));
        assertFalse(V1Util.isNullOrEmpty("toast"));
    }

}
