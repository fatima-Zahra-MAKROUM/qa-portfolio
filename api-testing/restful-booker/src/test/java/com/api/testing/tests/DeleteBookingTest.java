package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.utils.BookingUtils;
import com.api.testing.utils.ConfigReader;
import com.api.testing.utils.Specs;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteBookingTest extends BaseTest {
    @Test
    public void deleteBookingTest() {

        int bookingId = BookingUtils.createBooking();
        given()
                .spec(Specs.authRequestSpec())
                .pathParam("id", bookingId)
        .when()
                .delete("/booking/{id}")
        .then()
                .statusCode(201)
                .body(equalTo("Created"));



        given()
                .pathParam("id", bookingId)
        .when()
                .get("/booking/{id}")
        .then()
                .statusCode(404);
    }

    @Test
    public void deleteBookingWithoutAuthShouldReturn403() {

        int bookingId = BookingUtils.createBooking();
        given()
                .pathParam("id", bookingId)
        .when()
                .delete("/booking/{id}")
        .then()
                .statusCode(403)
                .body(equalTo("Forbidden"));



        given()
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(200);
    }

    @Test
    public void deleteBookingWithInvalidTokenShouldReturn403() {
        int bookingId = BookingUtils.createBooking();

        given()
                .cookie("token", "invalidtoken123")
                .pathParam("id", bookingId)
        .when()
                .delete("/booking/{id}")
        .then()
                .statusCode(403)
                .body(equalTo("Forbidden"));

        given()
                .pathParam("id", bookingId)
        .when()
                .get("/booking/{id}")
        .then()
                .statusCode(200);
    }

    @Test
    public void deleteBookingWithBasicAuthTest() {
        int bookingId = BookingUtils.createBooking();

        given()
                .auth().preemptive().basic(ConfigReader.getUsername(), ConfigReader.getPassword())
                .pathParam("id", bookingId)
                .when()
                .delete("/booking/{id}")
                .then()
                .statusCode(201)
                .body(equalTo("Created"));

        given()
                .pathParam("id", bookingId)
                .when()
                .get("/booking/{id}")
                .then()
                .statusCode(404);
    }

}
