package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetBookingTest extends BaseTest {
    @Test
    public void getBookingListTest(){
        given()
                .accept("application/json")
        .when()
                .get("/booking")
        .then()
                .statusCode(200)
                .body("$",not(empty()))
                .body("[0].bookingid",notNullValue());
    }
}
