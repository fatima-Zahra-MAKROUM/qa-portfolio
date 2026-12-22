package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.utils.Specs;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetBookingTest extends BaseTest {
    @Test
    public void getBookingListTest(){
        given()
                .spec(Specs.requestSpec())
        .when()
                .get("/booking")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("$",not(empty()))
                .body("[0].bookingid",notNullValue());
    }

    @Test
    public void filterByUnknownNameShouldReturnEmptyList() {
        given()
                .spec(Specs.requestSpec())
                .queryParam("firstname", "zzzzzzzzzzzzz")
        .when()
                .get("/booking")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("$", empty());
    }
}
