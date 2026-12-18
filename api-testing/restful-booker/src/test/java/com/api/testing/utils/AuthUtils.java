package com.api.testing.utils;

import com.api.testing.models.AuthRequest;

import static io.restassured.RestAssured.given;

public class AuthUtils {
    public static String getToken() {
        AuthRequest authRequest = new AuthRequest(
                ConfigReader.getUsername(),
                ConfigReader.getPassword());

        return given()
                .spec(Specs.requestSpec())
                    .body(authRequest)
               .when()
                    .post("/auth")
               .then()
                    .spec(Specs.responseSpec200())
                    .spec(Specs.expectContentType())
                    .extract().path("token");
    }

}
