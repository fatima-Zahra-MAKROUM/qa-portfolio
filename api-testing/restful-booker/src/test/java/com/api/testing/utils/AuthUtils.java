package com.api.testing.utils;

import com.api.testing.models.AuthRequest;

import static io.restassured.RestAssured.given;

public class AuthUtils {
    public static String getToken() {
        AuthRequest authRequest = new AuthRequest("admin", "password123");

        return given()
                    .contentType("application/json")
                    .accept("application/json")
                    .body(authRequest)
               .when()
                    .post("/auth")
               .then()
                    .statusCode(200)
                    .extract().path("token");
    }

}
