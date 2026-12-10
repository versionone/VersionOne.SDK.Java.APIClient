package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.versionone.utils.Version;

import org.junit.jupiter.api.Test;


public class VersionTests {
	
	@Test
	public void All() {
		String version = "1.2.3.4";
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(2, testMe.getMinor());
		assertEquals(3, testMe.getBuild());
		assertEquals(4, testMe.getRevision());
		assertEquals(version, testMe.toString());
	}

	@Test
	public void ImpliedRevision() {
		String version = "1.2.3";
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(2, testMe.getMinor());
		assertEquals(3, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.2.3.0", testMe.toString());
	}
	
	@Test
	public void ImpliedBuildAndRevision() {
		String version = "1.2";
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(2, testMe.getMinor());
		assertEquals(0, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.2.0.0", testMe.toString());
	}
	
	@Test
	public void ImpliedMinorAndBuildAndRevision() {
		String version = "1";
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(0, testMe.getMinor());
		assertEquals(0, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.0.0.0", testMe.toString());
	}

	@Test
	public void EmptyString() {
		String version = "";
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(0, testMe.getMinor());
		assertEquals(0, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.0.0.0", testMe.toString());
	}
	
	@Test
	public void NullString() {
		String version = null;
		Version testMe = new Version(version);
		assertEquals(1, testMe.getMajor());
		assertEquals(0, testMe.getMinor());
		assertEquals(0, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.0.0.0", testMe.toString());
	}

	@Test
	public void DefaultConstructor() {
		Version testMe = new Version();
		assertEquals(1, testMe.getMajor());
		assertEquals(0, testMe.getMinor());
		assertEquals(0, testMe.getBuild());
		assertEquals(0, testMe.getRevision());
		assertEquals("1.0.0.0", testMe.toString());
	}
	
}
