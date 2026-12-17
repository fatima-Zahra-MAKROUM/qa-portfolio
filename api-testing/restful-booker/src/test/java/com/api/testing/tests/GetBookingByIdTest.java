package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class GetBookingByIdTest extends BaseTest {

    @Test
    public void getBookingByIdTest() {
        int id = given()
                    .accept("application/json")
                .when()
                    .get("/booking")
                .then()
                    .statusCode(200)
                    .extract().path("[0].bookingid");

        given()
                .accept("application/json")
                .pathParam("id", id)
        .when()
                .get("/booking/{id}")
        .then()
                .statusCode(200)
                .body("firstname", notNullValue())
                .body("lastname", notNullValue())
                .body("totalprice", notNullValue())
                .body("bookingdates.checkin", notNullValue())
                .body("bookingdates.checkout", notNullValue());
    }
}
