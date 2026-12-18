package com.api.testing.utils;

import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;

import static io.restassured.RestAssured.given;

public class BookingUtils {
    public static int createBooking(){
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking booking = new Booking("Sofia", "QaTest", 2000, true, bookingDates, "Breakfast");

        return given()
                    .spec(Specs.requestSpec())
                    .body(booking)
               .when()
                    .post("/booking")
               .then()
                    .spec(Specs.responseSpec200())
                    .spec(Specs.expectContentType())
                    .extract().path("bookingid");
    }
}
