package com.api.testing.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;


public class BaseTest {
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }
}

