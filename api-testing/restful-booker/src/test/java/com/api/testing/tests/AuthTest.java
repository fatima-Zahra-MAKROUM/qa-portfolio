package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import  com.api.testing.utils.AuthUtils;
import org.testng.Assert;
import org.testng.annotations.Test;


public class AuthTest extends BaseTest {
    @Test
    public void authTest(){
        String token= AuthUtils.getToken();
        Assert.assertNotNull(token);
        Assert.assertFalse(token.isEmpty());
    }
}
