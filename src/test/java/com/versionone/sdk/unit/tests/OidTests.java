package com.versionone.sdk.unit.tests;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.DB;
import com.versionone.Oid;
import com.versionone.apiclient.exceptions.OidException;
import com.versionone.apiclient.interfaces.IAssetType;

public class OidTests extends MetaTestBase {

	@Override
	protected String getMetaTestKeys() {
		return "OidTester";
	}
	
	@Test
	public void InvalidAssetType()
	{
		assertThrows(IllegalArgumentException.class, () -> {
			new Oid(null, null, null);
		});
	}

	@Test
	public void InvalidID()
	{
		assertThrows(IllegalArgumentException.class, () -> {
			new Oid(getStoryAssetType(), new DB.Int(), new DB.Int());
		});
	}
	
	
	@Test public void AssetType()
	{
		Oid o = new Oid(getStoryAssetType(), 5, new DB.Int());
		Assertions.assertEquals("Story",o.getAssetType().getToken());
	}
	
	@Test public void Key()
	{
		IAssetType assetType = getStoryAssetType();
		Oid o = new Oid(assetType, 5, new DB.Int());
		Assertions.assertEquals(5,o.getKey());
	}		
	
	@Test public void Moment()
	{
		IAssetType assetType = getStoryAssetType();	
		Oid o = new Oid(assetType, 5, 10);
		Assertions.assertEquals(10,o.getMoment());
	}
	
	@Test public void NullToken()
	{
		Assertions.assertEquals("NULL", Oid.Null.getToken());
	}
	
	@Test public void MomentedToken()
	{
		IAssetType assetType = getStoryAssetType();	
		Oid o = new Oid(assetType, 5, 10);
		Assertions.assertTrue(o.hasMoment());
		Assertions.assertEquals("Story:5:10",o.getToken());
	}
	
	@Test public void MomentlessOid()
	{
		IAssetType assetType = getStoryAssetType();
		Oid o = new Oid(assetType,5,10);
		Oid m = new Oid(assetType,5);
		Oid oo = o.getMomentless();
		Assertions.assertEquals(m,oo);
	}
	
	@Test public void OidNotEqual()
	{
		IAssetType assetType = getStoryAssetType();
		Oid o = new Oid(assetType,5,10);
		Oid m = new Oid(assetType,5,new DB.Int());
		Assertions.assertTrue(m != o);
	}
	
	@Test public void OidWithoutMomentIsMomentless()
	{
        Oid o = new Oid(getStoryAssetType(), 5, new DB.Int());
        Assertions.assertEquals(o.getMomentless(), o);
        Assertions.assertSame(o.getMomentless(), o);
    }

	private IAssetType getStoryAssetType()
    {
        return getMeta().getAssetType("Story");
	}
	
	@Test public void OidNotNull()
	{
		Oid o = new Oid(getStoryAssetType(),5,new DB.Int());
		Assertions.assertFalse(o.equals(null));
	}

	@Test public void OidEqualSelf()
	{
		Oid o = new Oid(getStoryAssetType(),5,new DB.Int());
		Assertions.assertTrue(o.equals(o));
	}
	
	@Test public void FromTokenIsNull() throws OidException {
        Oid o = Oid.fromToken("NULL", getMeta());
        Assertions.assertEquals(Oid.Null, o);
        Assertions.assertSame(Oid.Null, o);
        Assertions.assertEquals(Oid.Null.hashCode(), o.hashCode());
    }
	
	@Test public void FromToken() throws OidException
    {
		Oid o = Oid.fromToken("Story:5", getMeta());
		Assertions.assertEquals("Story:5",o.getToken());
	}
	
	@Test public void FromTokenWithMoment() throws OidException
    {
		Oid o = Oid.fromToken("Story:5:6", getMeta());
		Assertions.assertEquals("Story:5:6",o.getToken());
	}
	
	@Test public void InvalidOidToken()
	{
		assertThrows(OidException.class, () -> {
			Oid o = Oid.fromToken("Blah:5:6", getMeta());
			Assertions.assertNull(o);
		});
	}		
	
	@Test public void InvalidOidTokenBadId()
	{
		assertThrows(OidException.class, () -> {
			Oid o = Oid.fromToken("Story", getMeta());
			Assertions.assertNull(o);
		});
	}
	
	@Test
	public void HashCodeAndEqualsTest() throws OidException
    {
        Oid oid = new Oid(getMeta().getAssetType("Story"), 5, null);
        Oid oid2 = Oid.fromToken("Story:5", getMeta());
        Assertions.assertEquals(oid, oid2);
        Assertions.assertEquals(oid.hashCode(), oid2.hashCode());
    }

	@Test
	public void HashCodeAndEqualsWithMomentsTest() throws OidException
    {
        Oid oid = new Oid(getMeta().getAssetType("Story"), 5, 555);
        Oid oid2 = Oid.fromToken("Story:5:555", getMeta());
        Oid anotherOid = Oid.fromToken("Story:5:666", getMeta());
        Oid momentlessOid = Oid.fromToken("Story:5", getMeta());
        Assertions.assertTrue(oid.equals(oid2));
        Assertions.assertEquals(oid.hashCode(), oid2.hashCode());
        Assertions.assertFalse(oid.equals(anotherOid));
        Assertions.assertFalse(oid.equals(momentlessOid));
        Assertions.assertFalse(momentlessOid.equals(anotherOid));
    }

	@Test
	public void NullHashCodeTest()
	{
		Assertions.assertEquals(0,Oid.Null.hashCode());
	}

    @Test
    public void NullEqualsTest() throws OidException
    {
        Assertions.assertFalse(Oid.Null.equals(Oid.fromToken("Story:5", getMeta())));
        Assertions.assertFalse(Oid.fromToken("Story:5", getMeta()).equals(Oid.Null));
    }
}
