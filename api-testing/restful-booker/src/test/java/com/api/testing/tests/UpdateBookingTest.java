package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.utils.AuthUtils;
import com.api.testing.utils.BookingUtils;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateBookingTest extends BaseTest {
    @Test
    public void updateBookingTest(){
        int bookingId = BookingUtils.createBooking();
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking bookingUpdated = new Booking("SofiaUpdated", "QaTestUpdated", 2500, true, bookingDates, "Breakfast");
            given()
                .contentType("application/json")
                .accept("application/json")
                .cookie("token", AuthUtils.getToken())
                .body(bookingUpdated)
                .pathParam("id", bookingId)
            .when()
                .put("/booking/{id}")
            .then()
                .statusCode(200)
                    .body(
                            "firstname", equalTo(bookingUpdated.getFirstname()),
                            "lastname", equalTo(bookingUpdated.getLastname()),
                            "totalprice", equalTo(bookingUpdated.getTotalprice()),
                            "depositpaid", equalTo(bookingUpdated.isDepositpaid()),
                            "bookingdates.checkin", equalTo(bookingUpdated.getBookingdates().getCheckin()),
                            "bookingdates.checkout", equalTo(bookingUpdated.getBookingdates().getCheckout()),
                            "additionalneeds", equalTo(bookingUpdated.getAdditionalneeds())
                    );    }


    @Test
    public void partialUpdateBookingTest() {
        int id = BookingUtils.createBooking();
        Map<String, Object> bookingData = new HashMap<>();
        bookingData.put("lastname", "NewLastName");
        given()
                .contentType("application/json")
                .accept("application/json")
                .cookie("token", AuthUtils.getToken())
                .body(bookingData)
                .pathParam("id", id)
        .when()
                .patch("/booking/{id}")
        .then()
                .statusCode(200)
                .body("lastname", equalTo(bookingData.get("lastname")));
    }

}


