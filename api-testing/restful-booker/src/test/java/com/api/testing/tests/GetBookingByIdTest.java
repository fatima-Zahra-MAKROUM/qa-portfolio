package com.api.testing.tests;

import io.qameta.allure.Feature;
import com.api.testing.base.BaseTest;
import com.api.testing.utils.BookingUtils;
import com.api.testing.utils.Specs;
import io.restassured.path.xml.XmlPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Feature("Get Booking")
public class GetBookingByIdTest extends BaseTest {

    @Test(description = "TC-BOOK-14: get an existing id")
    public void getBookingByIdTest() {
        int id = BookingUtils.createBooking();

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

    @Test(description = "TC-BOOK-15: get a non-existent id")
    public void getBookingWithNonExistentIdShouldReturn404() {
        given()
                .pathParam("id", 99999999)
        .when()
                .get("/booking/{id}")
        .then()
                .statusCode(404)
                .body(equalTo("Not Found"));
    }

    @Test(description = "TC-BOOK-18: XML response")
    public void getBookingAsXmlTest() {
        int bookingId = BookingUtils.createBooking();

        String response = given()
                .accept("application/xml")
                .pathParam("id", bookingId)
        .when()
                .get("/booking/{id}")
        .then()
                .statusCode(200)
                .extract().asString();

        XmlPath xml = new XmlPath(response);
        Assert.assertEquals(xml.getString("booking.firstname"), "Sofia");
        Assert.assertEquals(xml.getString("booking.lastname"), "QaTest");
        Assert.assertEquals(xml.getInt("booking.totalprice"), 2000);
    }
}