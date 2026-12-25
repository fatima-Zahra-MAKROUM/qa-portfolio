package com.api.testing.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetBookingSteps {
    private Response response;

    @When("I search for the booking with id {word}")
    public void searchBookingById(String word) {
        response = given()
                .pathParam("id", word)
                .when()
                .get("/booking/{id}");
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
}

