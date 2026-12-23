package com.api.testing.base;

import com.api.testing.utils.ConfigReader;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import io.qameta.allure.restassured.AllureRestAssured;


public class BaseTest {
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getBaseUrl();
        RestAssured.replaceFiltersWith(new AllureRestAssured());
    }
}

