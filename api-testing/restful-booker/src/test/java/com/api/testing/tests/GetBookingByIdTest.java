package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.utils.Specs;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class GetBookingByIdTest extends BaseTest {

    @Test
    public void getBookingByIdTest() {
        int id = given()
                    .spec(Specs.requestSpec())
                .when()
                    .get("/booking")
                .then()
                    .spec(Specs.responseSpec200())
                    .spec(Specs.expectContentType())
                    .extract().path("[0].bookingid");

        given()
                .spec(Specs.requestSpec())
                .pathParam("id", id)
        .when()
                .get("/booking/{id}")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("firstname", notNullValue())
                .body("lastname", notNullValue())
                .body("totalprice", notNullValue())
                .body("bookingdates.checkin", notNullValue())
                .body("bookingdates.checkout", notNullValue());
    }

    @Test
    public void getBookingWithNonExistentIdShouldReturn404() {
        given()
                .pathParam("id",99999999)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(404)
                .body(equalTo("Not Found"));
    }
}
