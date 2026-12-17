package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.models.BookingResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CreateBookingTest extends BaseTest {

    @Test
    public void createBookingTest(){

        BookingDates bookingDates=new BookingDates("2026-12-20","2026-12-25");
        Booking booking =new Booking("FnTest","LnTest",150,true,bookingDates,"Breakfast");

        given()
                .contentType("application/json")
                .accept("application/json")
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("bookingid",notNullValue())
                .body(
                        "booking.firstname", equalTo(booking.getFirstname()),
                        "booking.lastname", equalTo(booking.getLastname()),
                        "booking.totalprice", equalTo(booking.getTotalprice()),
                        "booking.depositpaid", equalTo(booking.isDepositpaid()),
                        "booking.bookingdates.checkin",equalTo(booking.getBookingdates().getCheckin()),
                        "booking.bookingdates.checkout",equalTo(booking.getBookingdates().getCheckout()),
                        "booking.additionalneeds",equalTo(booking.getAdditionalneeds())
                );

    }

    @Test
    public void createBookingDeserializationTest()
    {
        BookingDates bookingDates=new BookingDates("2026-12-20","2026-12-25");
        Booking booking =new Booking("FnTest","LnTest",150,true,bookingDates,"Breakfast");

        BookingResponse bookingResponse =given()
                .contentType("application/json")
                .accept("application/json")
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().as(BookingResponse.class);
        Assert.assertTrue(bookingResponse.getBookingid() > 0);
        Assert.assertEquals(bookingResponse.getBooking().getFirstname(),booking.getFirstname());
        Assert.assertEquals(bookingResponse.getBooking().getLastname(),booking.getLastname());
        Assert.assertEquals(bookingResponse.getBooking().getTotalprice(),booking.getTotalprice());
        Assert.assertEquals(bookingResponse.getBooking().isDepositpaid(), booking.isDepositpaid());
        Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckin(),booking.getBookingdates().getCheckin());
        Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckout(),booking.getBookingdates().getCheckout());
        Assert.assertEquals(bookingResponse.getBooking().getAdditionalneeds(),booking.getAdditionalneeds());
    }
}
