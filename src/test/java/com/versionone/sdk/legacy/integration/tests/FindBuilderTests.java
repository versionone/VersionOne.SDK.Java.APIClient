package com.versionone.sdk.legacy.integration.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.AttributeSelection;
import com.versionone.apiclient.EnvironmentContext;
import com.versionone.apiclient.Query;
import com.versionone.apiclient.interfaces.IAssetType;
import com.versionone.apiclient.interfaces.IAttributeDefinition;
import com.versionone.apiclient.services.BuildResult;
import com.versionone.apiclient.services.FindBuilder;
import com.versionone.apiclient.services.QueryFind;

public class FindBuilderTests {

    private FindBuilder _target;
    private EnvironmentContext _context;

    @BeforeEach
    public void setup() throws Exception {
        _target = new FindBuilder();
        _context = new EnvironmentContext();
    }

    @AfterEach
    public void tearDown() {
        _context = null;
        _target = null;
    }

    @Test
    public void testBuildWithInvalidParameters()
    {
        IAssetType assetType = _context.getMetaModel().getAssetType("Member");
        _target.build(null, null);
        _target.build(new Query(assetType), new BuildResult());
        BuildResult result = new BuildResult();
        _target.build(new Query(assetType), result);
        assertEquals(0, result.getQueryParameterCount());
    }

    @Test
    public void testBuildWithValidParameters()
    {
        IAssetType assetType = _context.getMetaModel().getAssetType("Member");
        Query query = new Query(assetType);
        IAttributeDefinition nameAttribute = assetType.getAttributeDefinition("Username");
        query.getSelection().add(nameAttribute);
        AttributeSelection selection = new AttributeSelection();
        selection.add(nameAttribute);
        query.setFind(new QueryFind("admin", selection));
        BuildResult result = new BuildResult();
        _target.build(query, result);
        assertEquals(2, result.getQueryParameterCount()); //one part for find, one part for findin
        assertEquals("?find=admin&findin=Member.Username", result.toUrl());
    }

    @Test
    public void testQueryStringEscape()
    {
        IAssetType assetType = _context.getMetaModel().getAssetType("Member");
        Query query = new Query(assetType);
        IAttributeDefinition nameAttribute = assetType.getAttributeDefinition("Username");
        query.getSelection().add(nameAttribute);
        AttributeSelection selection = new AttributeSelection();
        selection.add(nameAttribute);
        query.setFind(new QueryFind("admin@mydomain.com", selection));  //make sure ampersand get url encoded
        BuildResult result = new BuildResult();
        _target.build(query, result);
        assertEquals(2, result.getQueryParameterCount()); //one part for find, one part for findin
        assertEquals("?find=admin%40mydomain.com&findin=Member.Username", result.toUrl());
    }

}
