package com.api.testing.tests;

import io.qameta.allure.Feature;
import com.api.testing.base.BaseTest;
import com.api.testing.models.Booking;
import com.api.testing.models.BookingDates;
import com.api.testing.utils.AuthUtils;
import com.api.testing.utils.Specs;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Feature("End-to-End Flow")
public class BookingFlowTest extends BaseTest {

    private int bookingId;
    private String token;
    private Booking booking;

    @BeforeClass
    public void setUpToken() {
        this.token = AuthUtils.getToken();
    }

    @Test(description = "TC-FLOW-01: 1. create")
    public void createBookingFlow(){
        BookingDates bookingDates=new BookingDates("2026-12-20","2026-12-25");
        this.booking =new Booking("FnTest","LnTest",150,true,bookingDates,"Breakfast");
        this.bookingId =  given()
                                    .spec(Specs.requestSpec())
                                    .body(booking)
                            .when()
                                    .post("/booking")
                            .then()
                                    .spec(Specs.responseSpec200())
                                    .spec(Specs.expectContentType())
                                    .body("bookingid",notNullValue())
                                    .extract().path("bookingid");
    }

    @Test(dependsOnMethods = "createBookingFlow", description = "TC-FLOW-01: 2. read")
    public void getBookingFlow() {
        given()
                .spec(Specs.requestSpec())
                .pathParam("id", bookingId)
        .when()
                .get("/booking/{id}")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("firstname", equalTo(booking.getFirstname()),
                        "lastname", equalTo(booking.getLastname()),
                        "totalprice", equalTo(booking.getTotalprice()));
    }

    @Test(dependsOnMethods = "getBookingFlow", description = "TC-FLOW-01: 3. update")
    public void updateBookingFlow(){
        BookingDates bookingDates = new BookingDates("2026-12-20", "2026-12-25");
        Booking bookingUpdated = new Booking("SofiaUpdated", "QaTestUpdated", 2500, true, bookingDates, "Breakfast");
        given()
                .spec(Specs.requestSpec())
                .cookie("token",token)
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
    @Test(dependsOnMethods = "updateBookingFlow", description = "TC-FLOW-01: 4. delete and verify")
    public void deleteBookingFlow(){
        given()
                .cookie("token",token)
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