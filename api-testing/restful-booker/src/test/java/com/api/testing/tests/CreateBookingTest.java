package com.api.testing.tests;

import io.qameta.allure.Feature;
import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.models.BookingResponse;
import com.api.testing.utils.Specs;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Feature("Create Booking")
public class CreateBookingTest extends BaseTest {

    @Test(description = "TC-BOOK-19: create a valid booking")
    public void createBookingTest() {

        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking booking = new Booking("FnTest", "LnTest", 150, true, bookingDates, "Breakfast");

        given()
                .spec(Specs.requestSpec())
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("bookingid", notNullValue())
                .body(
                        "booking.firstname", equalTo(booking.getFirstname()),
                        "booking.lastname", equalTo(booking.getLastname()),
                        "booking.totalprice", equalTo(booking.getTotalprice()),
                        "booking.depositpaid", equalTo(booking.isDepositpaid()),
                        "booking.bookingdates.checkin", equalTo(booking.getBookingdates().getCheckin()),
                        "booking.bookingdates.checkout", equalTo(booking.getBookingdates().getCheckout()),
                        "booking.additionalneeds", equalTo(booking.getAdditionalneeds())
                );

    }

    @Test(description = "TC-BOOK-19: create a booking (deserialization)")
    public void createBookingDeserializationTest() {
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking booking = new Booking("FnTest", "LnTest", 150, true, bookingDates, "Breakfast");

        BookingResponse bookingResponse = given()
                                            .spec(Specs.requestSpec())
                                            .body(booking)
                                        .when()
                                            .post("/booking")
                                        .then()
                                            .spec(Specs.responseSpec200())
                                            .spec(Specs.expectContentType())
                                            .extract().as(BookingResponse.class);
        Assert.assertTrue(bookingResponse.getBookingid() > 0);
        Assert.assertEquals(bookingResponse.getBooking().getFirstname(), booking.getFirstname());
        Assert.assertEquals(bookingResponse.getBooking().getLastname(), booking.getLastname());
        Assert.assertEquals(bookingResponse.getBooking().getTotalprice(), booking.getTotalprice());
        Assert.assertEquals(bookingResponse.getBooking().isDepositpaid(), booking.isDepositpaid());
        Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckin(),booking.getBookingdates().getCheckin());
        Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckout(), booking.getBookingdates().getCheckout());
        Assert.assertEquals(bookingResponse.getBooking().getAdditionalneeds(), booking.getAdditionalneeds());
    }

    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {
        return new Object[][]{
                {"Sofia", "Martin", 250, true, "2026-12-20", "2026-12-25", "Breakfast"},
                {"Adam", "Smith", 400, false, "2026-12-21", "2026-12-26", "Lunch"},
                {"Lina", "Karim", 150, true, "2026-12-22", "2026-12-27", "Dinner"}
        };
    }

    @Test(dataProvider = "bookingData", description = "TC-BOOK-19: create a booking (data-driven)")
    public void createBookingDataDrivenTest(String firstname, String lastname, int totalprice, boolean depositpaid, String checkin, String checkout, String additionalneeds) {
        BookingDates bookingDates = new BookingDates(checkin, checkout);
        Booking booking = new Booking(firstname, lastname, totalprice, depositpaid, bookingDates, additionalneeds);

        given()
                .spec(Specs.requestSpec())
                .body(booking)
        .when()
                .post("/booking")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body(
                        "booking.firstname", equalTo(booking.getFirstname()),
                        "booking.lastname", equalTo(booking.getLastname()),
                        "booking.totalprice", equalTo(booking.getTotalprice()),
                        "booking.depositpaid", equalTo(booking.isDepositpaid()),
                        "booking.additionalneeds", equalTo(booking.getAdditionalneeds())
                );
    }

    @Test(groups = "known-bugs", description = "TC-BOOK-23: create with an empty body")
    public void createBookingWithEmptyBodyShouldReturn400() {
        given()
                .spec(Specs.requestSpec())
                .body("{}")
        .when()
                .post("/booking")
        .then()
                .statusCode(400);
    }
}