package com.versionone.sdk.unit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.exceptions.MetaException;
import com.versionone.apiclient.exceptions.V1Exception;
import com.versionone.apiclient.interfaces.IAttributeDefinition;
import com.versionone.apiclient.interfaces.IAttributeDefinition.AttributeType;

public class AttributeDefinitionTests extends MetaTestBase {

	@Override
	protected String getMetaTestKeys() {
		return "AttributeDefinitionTester";
	}

	@Test
	public void InvalidAttribute() {
		try {
			getMeta().getAttributeDefinition("Story.Blah");
		} catch (MetaException e) {
			Assertions.assertEquals("Unknown AttributeDefinition: Story.Blah", e.getMessage());
		}
	}

	@Test
	public void TextAttribute() throws V1Exception {
		IAttributeDefinition def = getMeta().getAttributeDefinition("Story.Name");
		Assertions.assertEquals("Story", def.getAssetType().getToken());
		Assertions.assertEquals("Name", def.getName());
		Assertions.assertEquals(IAttributeDefinition.AttributeType.Text, def.getAttributeType());
		Assertions.assertEquals("BaseAsset.Name", def.getBase().getToken());
		Assertions.assertEquals("AttributeDefinition'Name'Story", def.getDisplayName());
		Assertions.assertFalse(def.isMultiValue());
		Assertions.assertFalse(def.isReadOnly());
		Assertions.assertTrue(def.isRequired());
	}
	
	@Test
	public void GuidAttribute() throws V1Exception {
		IAttributeDefinition def = getMeta().getAttributeDefinition("Publication.Payload");
		Assertions.assertEquals("Publication", def.getAssetType().getToken());
		Assertions.assertEquals("Payload", def.getName());
		Assertions.assertEquals(IAttributeDefinition.AttributeType.Guid, def.getAttributeType());
		Assertions.assertEquals("AttributeDefinition'Payload'Publication", def.getDisplayName());
		Assertions.assertFalse(def.isMultiValue());
		Assertions.assertFalse(def.isReadOnly());
		Assertions.assertTrue(def.isRequired());
	}
	
	@Test
	public void TestBooleanCoerce() throws V1Exception
	{
		// get a Boolean Attribute
		IAttributeDefinition attributeDef = getMeta().getAttributeDefinition("Note.Personal");
		Boolean boolValue = Boolean.valueOf(true);
		
		// Coerce intrinsic value 
		Object result = attributeDef.coerce(true);
		validateBitTrue(result);
		
		// Coerce Boolean class instance 
		result = attributeDef.coerce(boolValue);
		validateBitTrue(result);
		
		// Coerce string value
		result = attributeDef.coerce(boolValue.toString());
		validateBitTrue(result);
		
		result = attributeDef.coerce("true");
		validateBitTrue(result);
		
		result = attributeDef.coerce("True");
		validateBitTrue(result);
	}
	
	@Test 
	public void CanParseGuidAttributeDefinitionType() {
		IAttributeDefinition def = getMeta().getAttributeDefinition("Publication.Payload");
		Assertions.assertEquals(AttributeType.Guid, def.getAttributeType());
	}
	
	
	private void validateBitTrue(Object testMe) {
		Assertions.assertNotNull(testMe);
		Assertions.assertTrue(testMe instanceof Boolean);
		Assertions.assertTrue(((Boolean)testMe).booleanValue());
	}
}
