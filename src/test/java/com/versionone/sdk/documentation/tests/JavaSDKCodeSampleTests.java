package com.versionone.sdk.documentation.tests;

import java.util.Date;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.versionone.Oid;
import com.versionone.apiclient.Asset;
import com.versionone.apiclient.AssetState;
import com.versionone.apiclient.Query;
import com.versionone.apiclient.filters.AndFilterTerm;
import com.versionone.apiclient.filters.FilterTerm;
import com.versionone.apiclient.interfaces.IAssetType;
import com.versionone.apiclient.interfaces.IAttributeDefinition;
import com.versionone.apiclient.services.QueryResult;

public class JavaSDKCodeSampleTests {

    private JavaSDKCodeSamples _docExamples;

    @BeforeEach
    public void SetUp() throws Exception {
        _docExamples = new JavaSDKCodeSamples();
    }

    @Test
    public void TestStoryAndDefectTrackingLevel() throws Exception {
        _docExamples.StoryAndDefectTrackingLevel();
    }

    @Test
    public void TestHistoryAsOfTime() throws Exception {
        Asset[] assets = _docExamples.HistoryAsOfTime();
        Assertions.assertNotNull(assets);
        Assertions.assertTrue(assets.length > 0);
    }

    @Test
    public void TestFindListOfAssets() throws Exception {
        Asset[] assets = _docExamples.FindListOfAssets();
        Assertions.assertNotNull(assets);
        Assertions.assertTrue(assets.length > 0);
    }

    @Test
    public void TestIsEffortTrackingEnabled() throws Exception{
        Assertions.assertTrue(_docExamples.IsEffortTrackingEnabled());
    }

    @Test
    public void TestSingleAsset() throws Exception {
        Asset member = _docExamples.SingleAsset();
        Assertions.assertNotNull(member);
        Assertions.assertEquals("Member:20", member.getOid().getToken());
    }

    @Test
    public void TestSingleAssetWithAttributes() throws Exception {
        Asset member = _docExamples.SingleAssetWithAttributes();
        Assertions.assertNotNull(member);
        Assertions.assertEquals("Member:20", member.getOid().getToken());
        Assertions.assertEquals(2, member.getAttributes().size());
    }

    @Test
    public void TestListOfAssets() throws Exception {
        Asset[] stories = _docExamples.ListOfAssets();
        Assertions.assertNotNull(stories);
        Assertions.assertTrue(stories.length > 0);
    }

    @Test
    public void TestFilterListOfAssets() throws Exception {
        Asset[] tasks = _docExamples.FilterListOfAssets();
        Assertions.assertNotNull(tasks);
        Assertions.assertTrue(tasks.length > 0);
    }

    @Test
    public void TestSortListOfAssets() throws Exception {
        Asset[] stories = _docExamples.SortListOfAssets();
        Assertions.assertNotNull(stories);
        Assertions.assertTrue(stories.length > 0);
    }

    @Test
    public void TestPageListOfAssets() throws Exception {
        Asset[] stories = _docExamples.PageListOfAssets();
        Assertions.assertNotNull(stories);
        Assertions.assertEquals(3, stories.length);
    }

    @Test
    public void TestHistorySingleAsset() throws Exception {
        Asset[] members = _docExamples.HistorySingleAsset();
        Assertions.assertNotNull(members);
        Assertions.assertTrue(members.length > 0);
    }

    @Test
    public void TestHistoryListOfAssets() throws Exception {
        Asset[] members = _docExamples.HistoryListOfAssets();
        Assertions.assertNotNull(members);
        Assertions.assertTrue(members.length > 0);
    }

    @Test
    public void TestUpdateScalarAttribute() throws Exception {
        Asset story = _docExamples.UpdateScalarAttribute();
        Assertions.assertNotNull(story);

        Query query = new Query(Oid.fromToken(story.getOid().getMomentless().getToken(), _docExamples.getMetaModel()));
        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        IAttributeDefinition nameAttribute = storyType.getAttributeDefinition("Name");
        query.getSelection().add(nameAttribute);
        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset actualStory = result.getAssets()[0];

        Assertions.assertEquals(story.getAttribute(nameAttribute).getValue(), actualStory.getAttribute(nameAttribute).getValue());
    }

    @Test
    public void TestUpdateSingleValueRelation() throws Exception {
        Asset story = _docExamples.UpdateSingleValueRelation();
        Assertions.assertNotNull(story);

        Query query = new Query(Oid.fromToken(story.getOid().getMomentless().getToken(), _docExamples.getMetaModel()));
        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        IAttributeDefinition sourceAttribute = storyType.getAttributeDefinition("Source");
        query.getSelection().add(sourceAttribute);
        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset actualStory = result.getAssets()[0];
        String expectedSource = story.getAttribute(sourceAttribute).getValue().toString();
        String actualSource = actualStory.getAttribute(sourceAttribute).getValue().toString();
        Assertions.assertEquals(expectedSource, actualSource);
    }

    @Test
    public void TestUpdateMultiValueRelation() throws Exception {
        Asset story = _docExamples.UpdateMultiValueRelation();
        Assertions.assertNotNull(story);

        Query query = new Query(Oid.fromToken(story.getOid().getMomentless().getToken(), _docExamples.getMetaModel()));
        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        IAttributeDefinition ownersAttribute = storyType.getAttributeDefinition("Owners");
        query.getSelection().add(ownersAttribute);
        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset actualStory = result.getAssets()[0];
        String expectedOwners = story.getAttribute(ownersAttribute).getValues()[0].toString();
        String actualOwners = actualStory.getAttribute(ownersAttribute).getValues()[0].toString();
        Assertions.assertEquals(expectedOwners, actualOwners);
    }

    @Test
    public void TestAddNewAsset() throws Exception {
        Asset story = _docExamples.AddNewAsset();
        Assertions.assertNotNull(story);

        Query query = new Query(Oid.fromToken(story.getOid().getMomentless().getToken(), _docExamples.getMetaModel()));
        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        IAttributeDefinition nameAttribute = storyType.getAttributeDefinition("Name");
        query.getSelection().add(nameAttribute);
        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset actualStory = result.getAssets()[0];
        Assertions.assertNotNull(actualStory);
        Assertions.assertEquals(story.getAttribute(nameAttribute).getValue(), actualStory.getAttribute(nameAttribute).getValue());
    }

    @Test
    public void TestDeleteAsset() throws Exception {
        Oid deletedStoryID = _docExamples.DeleteAsset();
        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        Query query = new Query(storyType);
        IAttributeDefinition assetState = storyType.getAttributeDefinition("AssetState");
        IAttributeDefinition idAttribute = storyType.getAttributeDefinition("ID");
        IAttributeDefinition isDeleted = storyType.getAttributeDefinition("IsDeleted");
        query.getSelection().add(assetState);

        FilterTerm idTerm = new FilterTerm(idAttribute);
        idTerm.equal(deletedStoryID.getMomentless());

        FilterTerm isDeletedTerm = new FilterTerm(isDeleted);
        isDeletedTerm.equal(true);
        query.setFilter(new AndFilterTerm(idTerm, isDeletedTerm));

        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset deletedStory = result.getAssets()[0];
        Assertions.assertNotNull(deletedStory);
        Assertions.assertEquals(AssetState.Deleted.value(), deletedStory.getAttribute(assetState).getValue());
    }

    @Test
    public void TestInactivateAsset() throws Exception {
        Asset inactiveStory = _docExamples.CloseAsset();
        IAttributeDefinition assetState = _docExamples.getMetaModel().getAttributeDefinition("Story.AssetState");
        Assertions.assertEquals(AssetState.Closed.value(), inactiveStory.getAttribute(assetState).getValue());
    }

    @Test
    public void TestReOpenAsset() throws Exception {
        Asset activeStory = _docExamples.ReOpenAsset();
        IAttributeDefinition assetState = _docExamples.getMetaModel().getAttributeDefinition("Story.AssetState");
        Assertions.assertEquals(AssetState.Active.value(), activeStory.getAttribute(assetState).getValue());
    }

    @Test @Disabled("Test won't run without a properly configured proxy.")
    public void createStoryThroughProxyTest() throws Exception {
        String storyName = "proxy story test " + new Date();
        String projectToken = "Scope:0";
        Asset story = _docExamples.createStoryThroughProxy(storyName, projectToken);
        IAttributeDefinition nameDef = story.getAssetType().getAttributeDefinition("Name");

        Assertions.assertEquals(storyName, story.getAttribute(nameDef).getValue());

        IAssetType storyType = _docExamples.getMetaModel().getAssetType("Story");
        Query query = new Query(storyType);
        IAttributeDefinition nameAttribute = storyType.getAttributeDefinition("Name");
        IAttributeDefinition idAttribute = storyType.getAttributeDefinition("ID");
        query.getSelection().add(nameAttribute);
        FilterTerm idTerm = new FilterTerm(idAttribute);
        idTerm.equal(story.getOid());
        query.setFilter(idTerm);

        QueryResult result = _docExamples.getServices().retrieve(query);
        Asset storyWithoutProxy = result.getAssets()[0];

        Assertions.assertEquals(storyName, storyWithoutProxy.getAttribute(nameDef).getValue());
    }
}
