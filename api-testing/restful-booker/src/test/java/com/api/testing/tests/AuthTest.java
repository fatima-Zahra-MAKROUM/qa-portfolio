package com.api.testing.tests;

import com.api.testing.base.BaseTest;
import com.api.testing.models.AuthRequest;
import com.api.testing.utils.AuthUtils;
import com.api.testing.utils.Specs;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.nullValue;

@Feature("Authentification")
public class AuthTest extends BaseTest {
    @Test
    @Severity(SeverityLevel.BLOCKER)
    public void authTest(){
        String token= AuthUtils.getToken();
        Assert.assertNotNull(token);
        Assert.assertFalse(token.isEmpty());
    }

    @DataProvider(name = "badCredentials")
    public Object[][] badCredentials() {
        return new Object[][] {
                {"TC-AUTH-02", "admin", "wrongpassword"},
                {"TC-AUTH-03", "wrongusername", "password123"},
                {"TC-AUTH-04", "wrongusername", "wrongpassword"}
        };
    }

    @Test(dataProvider = "badCredentials")
    public void authWithBadCredentialsShouldNotReturnToken(String testCase, String username, String password) {
        System.out.println("Exécution de " + testCase);

        AuthRequest authRequest = new AuthRequest(username, password);

        given()
                .spec(Specs.requestSpec())
                .body(authRequest)
        .when()
                .post("/auth")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("reason", equalTo("Bad credentials"))
                .body("token", nullValue());
    }

    @Test
    public void authWithEmptyBodyShouldNotReturnToken() {
        given()
                .spec(Specs.requestSpec())
                .body("{}")
        .when()
                .post("/auth")
        .then()
                .spec(Specs.responseSpec200())
                .spec(Specs.expectContentType())
                .body("reason", equalTo("Bad credentials"))
                .body("token", nullValue());
    }
}
