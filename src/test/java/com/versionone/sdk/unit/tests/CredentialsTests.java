package com.versionone.sdk.unit.tests;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.versionone.apiclient.Credentials;
import com.versionone.apiclient.interfaces.ICredentials;

public class CredentialsTests {

    private ICredentials _defaultTarget;

    @BeforeEach
    public void Setup() throws IOException {
        _defaultTarget = new Credentials();
    }

    @Test
    public void GetV1UserNameTest(){
        assertEquals("admin", _defaultTarget.getV1UserName());
    }

    @Test
    public void GetV1PasswordTest(){
        assertEquals("admin", _defaultTarget.getV1Password());
    }

}
