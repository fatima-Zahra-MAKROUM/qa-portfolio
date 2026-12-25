package com.api.testing.hooks;

import com.api.testing.utils.ConfigReader;
import io.cucumber.java.Before;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

public class Hooks {
    @Before
    public void setUp() {
        RestAssured.baseURI= ConfigReader.getBaseUrl();
        RestAssured.replaceFiltersWith(new AllureRestAssured());
    }
}
