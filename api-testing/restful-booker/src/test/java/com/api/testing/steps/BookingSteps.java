package com.api.testing.steps;

import com.api.testing.utils.AuthUtils;
import com.api.testing.utils.BookingUtils;
import com.api.testing.utils.Specs;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.nullValue;

public class BookingSteps {
    private Response response;
    private String token;
    private int bookingId;

    @Given("I am authenticated")
    public void authenticate() {
        token = AuthUtils.getToken();
    }

    @Given("a booking exists")
    public void createBooking() {
        bookingId = BookingUtils.createBooking();
    }

    @When("I search for the booking with id {word}")
    public void searchBookingById(String id) {
        response = given()
                .pathParam("id", id)
                .when()
                .get("/booking/{id}");
    }

    @When("I update the booking with:")
    public void updateBooking(Map<String, Object> fields) {
        response = given()
                        .spec(Specs.requestSpec())
                        .cookie("token",token)
                        .pathParam("id",bookingId)
                        .body(fields)
                   .when()
                        .patch("/booking/{id}");
    }

    @When("I update the booking with this body:")
    public void updateBookingWithBody(String json){
        response = given()
                        .spec(Specs.requestSpec())
                        .cookie("token",token)
                        .pathParam("id",bookingId)
                        .body(json)
                  .when()
                        .patch("/booking/{id}");
    }


    @When("I update the booking with id {int} with:")
    public void updateBookingById(int id,Map<String, Object> fields){
        response = given()
                .spec(Specs.requestSpec())
                .cookie("token",token)
                .pathParam("id",id)
                .body(fields)
                .when()
                .patch("/booking/{id}");
    }

    @Then("the status code should be {int}")
    public void verifyStatusCode(Integer expectedStatusCode) {
        response.then()
                .statusCode(expectedStatusCode);
    }

    @Then("the response body should be {string}")
    public void verifyResponseBody(String expectedBody) {
        response.then()
                .body(equalTo(expectedBody));
    }

    @Then("the firstname should be {string}")
    public void verifyFirstName(String firstname){
        response.then()
                .body("firstname",equalTo(firstname));
    }

    @Then("the totalprice should be {int}")
    public void verifyTotalPrice(int totalPrice){
        response.then()
                .body("totalprice",equalTo(totalPrice));
    }

    @Then("the response body should not contain the field {string}")
    public void verifyFieldIsAbsent(String fieldName){
        response.then()
                .body(fieldName,nullValue());
    }

}

