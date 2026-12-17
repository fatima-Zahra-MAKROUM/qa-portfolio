package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.utils.AuthUtils;
import com.api.testing.utils.BookingUtils;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteBookingTest extends BaseTest {
    @Test
    public void deleteBookingTest() {

        int bookingId = BookingUtils.createBooking();
        given()
                .cookie("token", AuthUtils.getToken())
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
