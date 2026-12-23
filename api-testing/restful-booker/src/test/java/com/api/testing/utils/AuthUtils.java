package com.api.testing.utils;

import com.api.testing.models.AuthRequest;

import static io.restassured.RestAssured.given;

public class AuthUtils {
    public static String getToken() {
        String password = System.getenv("API_PASSWORD");

        if (password == null || password.isEmpty()) {
            password = ConfigReader.getPassword();
        }

        AuthRequest authRequest = new AuthRequest(
                ConfigReader.getUsername(), password);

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
