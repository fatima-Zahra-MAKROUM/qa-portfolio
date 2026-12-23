package com.api.testing.tests;

import io.qameta.allure.Feature;
import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.utils.BookingUtils;
import com.api.testing.utils.Specs;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Feature("JSON Schema Validation")
public class SchemaValidationTest extends BaseTest {

    @Test(description = "Schema: GET /booking/{id}")
    public void getBookingShouldMatchSchema() {
        int bookingId = BookingUtils.createBooking();

        given()
                .spec(Specs.requestSpec())
                .pathParam("id", bookingId)
        .when()
                .get("/booking/{id}")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));
    }

    @Test(description = "Schema: POST /booking")
    public void createBookingShouldMatchSchema() {
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking booking = new Booking("Sofia", "QaTest", 2000, true, bookingDates, "Breakfast");

        given()
                .spec(Specs.requestSpec())
                .body(booking)
        .when()
                .post("/booking")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body(matchesJsonSchemaInClasspath("schemas/create-booking-schema.json"));
    }

    @Test(description = "Schema: GET /booking")
    public void getBookingListShouldMatchSchema() {
        given()
                .spec(Specs.requestSpec())
        .when()
                .get("/booking")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body(matchesJsonSchemaInClasspath("schemas/booking-list-schema.json"));
    }
}