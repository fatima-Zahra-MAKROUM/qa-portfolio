package com.api.testing.tests;

import io.qameta.allure.Feature;
import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.utils.BookingUtils;
import com.api.testing.utils.Specs;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@Feature("Update Booking")
public class UpdateBookingTest extends BaseTest {
    @Test(description = "TC-BOOK-33: valid PUT with cookie")
    public void updateBookingTest(){
        int bookingId = BookingUtils.createBooking();
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking bookingUpdated = new Booking("SofiaUpdated", "QaTestUpdated", 2500, true, bookingDates, "Breakfast");
            given()
                    .spec(Specs.requestSpec())
                    .spec(Specs.authRequestSpec())
                    .body(bookingUpdated)
                    .pathParam("id", bookingId)
            .when()
                    .put("/booking/{id}")
            .then()
                    .spec(Specs.responseSpec200())
                    .spec(Specs.expectContentType())
                    .body(
                            "firstname", equalTo(bookingUpdated.getFirstname()),
                            "lastname", equalTo(bookingUpdated.getLastname()),
                            "totalprice", equalTo(bookingUpdated.getTotalprice()),
                            "depositpaid", equalTo(bookingUpdated.isDepositpaid()),
                            "bookingdates.checkin", equalTo(bookingUpdated.getBookingdates().getCheckin()),
                            "bookingdates.checkout", equalTo(bookingUpdated.getBookingdates().getCheckout()),
                            "additionalneeds", equalTo(bookingUpdated.getAdditionalneeds())
                    );
    }


    @Test(description = "TC-BOOK-42: PATCH a single field")
    public void partialUpdateBookingTest() {
        int id = BookingUtils.createBooking();
        Map<String, Object> bookingData = new HashMap<>();
        bookingData.put("lastname", "NewLastName");
        given()
                .spec(Specs.requestSpec())
                .spec(Specs.authRequestSpec())
                .body(bookingData)
                .pathParam("id", id)
        .when()
                .patch("/booking/{id}")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("lastname", equalTo(bookingData.get("lastname")),
                        "firstname", equalTo("Sofia"));
    }


    @Test(description = "TC-BOOK-36: PUT without authentication")
    public void updateBookingWithoutAuthShouldReturn403(){
        int bookingId = BookingUtils.createBooking();
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking bookingUpdated = new Booking("SofiaUpdated", "QaTestUpdated", 2500, true, bookingDates, "Breakfast");
        given()
                .spec(Specs.requestSpec())
                .body(bookingUpdated)
                .pathParam("id", bookingId)
        .when()
                .put("/booking/{id}")
        .then()
                .statusCode(403)
                .body(equalTo("Forbidden"));
    }

    @Test(groups = "known-bugs", description = "TC-BOOK-44: PATCH a single nested date")
    public void patchCheckinOnlyShouldKeepCheckout() {
        int bookingId = BookingUtils.createBooking();

        Map<String, Object> dates = new HashMap<>();
        dates.put("checkin", "2026-12-21");

        Map<String, Object> body = new HashMap<>();
        body.put("bookingdates", dates);

        given()
                .spec(Specs.requestSpec())
                .spec(Specs.authRequestSpec())
        .body(body)
                .pathParam("id", bookingId)
        .when()
                .patch("/booking/{id}")
        .then()
                .spec(Specs.responseSpec200())
                .body("bookingdates.checkin", equalTo("2026-12-21"))
                .body("bookingdates.checkout", equalTo("2026-12-25"));
    }

    @Test(description = "TC-BOOK-39: PUT without firstname")
    public void updateBookingWithoutFirstnameShouldReturn400() {
        int bookingId = BookingUtils.createBooking();

        Map<String, Object> dates = new HashMap<>();
        dates.put("checkin", "2026-12-20");
        dates.put("checkout", "2026-12-25");

        Map<String, Object> body = new HashMap<>();
        body.put("lastname", "QaTestUpdated");
        body.put("totalprice", 2500);
        body.put("depositpaid", true);
        body.put("bookingdates", dates);
        body.put("additionalneeds", "Breakfast");

        given()
                .spec(Specs.requestSpec())
                .spec(Specs.authRequestSpec())
                .body(body)
                .pathParam("id", bookingId)
        .when()
                .put("/booking/{id}")
        .then()
                .statusCode(400)
                .body(equalTo("Bad Request"));
    }

}