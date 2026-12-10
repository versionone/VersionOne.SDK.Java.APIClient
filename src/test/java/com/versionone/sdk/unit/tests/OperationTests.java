package com.versionone.sdk.unit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.exceptions.MetaException;
import com.versionone.apiclient.exceptions.V1Exception;
import com.versionone.apiclient.interfaces.IOperation;

public class OperationTests extends MetaTestBase {

	@Override
	protected String getMetaTestKeys() {
		return "OperationTester";
	}

	@Test
	public void InvalidOperation() {
		try {
			getMeta().getOperation("Story.DoNothing");
		} catch (MetaException e) {
			Assertions.assertEquals("Unknown Operation: Story.DoNothing", e.getMessage());
		}
	}

	@Test
	public void BaseAssetDelete() throws V1Exception {
		IOperation op = getMeta().getOperation("BaseAsset.Delete");
		Assertions.assertEquals("BaseAsset", op.getAssetType().getToken());
		Assertions.assertEquals("BaseAsset.Delete", op.getToken());
		Assertions.assertEquals("Delete", op.getName());
		Assertions.assertEquals("BaseAsset.IsDeletable", op.getValidatorAttribute().getToken());
	}

	@Test
	public void LoadedByGetAssetType() throws V1Exception {
		getMeta().getAssetType("List");
		IOperation op = getMeta().getOperation("List.Delete");

		Assertions.assertEquals("List", op.getAssetType().getToken());
		Assertions.assertEquals("List.Delete", op.getToken());
		Assertions.assertEquals("Delete", op.getName());
		Assertions.assertEquals("List.IsDeletable", op.getValidatorAttribute().getToken());
	}

	@Test
	public void MetaModelLookupOperation() throws V1Exception {
		IOperation op = getMeta().getOperation("MyType.Delete");

		Assertions.assertEquals("MyType", op.getAssetType().getToken());
		Assertions.assertEquals("MyType.Delete", op.getToken());
		Assertions.assertEquals("Delete", op.getName());
		Assertions.assertNull(op.getValidatorAttribute());
	}
}
