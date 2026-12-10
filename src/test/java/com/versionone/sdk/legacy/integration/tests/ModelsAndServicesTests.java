package com.versionone.sdk.legacy.integration.tests;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.net.URISyntaxException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.Connectors;
import com.versionone.apiclient.ModelsAndServices;
import com.versionone.apiclient.interfaces.IConnectors;
import com.versionone.apiclient.interfaces.IModelsAndServices;

public class ModelsAndServicesTests {

    private IModelsAndServices _defaultTarget;
    private IModelsAndServices _nonDefaultTarget;

    @BeforeEach
    public void setup() throws Exception {
        _defaultTarget = new ModelsAndServices();
        IConnectors connectors = new Connectors();
        _nonDefaultTarget = new ModelsAndServices(connectors);
    }

    @Test
    public void testGetServices(){
        assertNotNull(_defaultTarget.getServices());
        assertNotNull(_nonDefaultTarget.getServices());
    }

    @Test
    public void testGetServicesWithProxy() throws URISyntaxException {
        assertNotNull(_defaultTarget.getServicesWithProxy());
        assertNotNull(_nonDefaultTarget.getServicesWithProxy());
    }

    @Test
    public void testGetMetaModel(){
        assertNotNull(_defaultTarget.getMetaModel());
        assertNotNull(_nonDefaultTarget.getMetaModel());
    }

    @Test
    public void testGetMetaModelWithProxy() throws URISyntaxException {
        assertNotNull(_defaultTarget.getMetaModelWithProxy());
        assertNotNull(_nonDefaultTarget.getMetaModelWithProxy());
    }

    @Test
    public void testGetV1Configuration() {
        assertNotNull(_defaultTarget.getV1Configuration());
        assertNotNull(_nonDefaultTarget.getV1Configuration());
    }



}
