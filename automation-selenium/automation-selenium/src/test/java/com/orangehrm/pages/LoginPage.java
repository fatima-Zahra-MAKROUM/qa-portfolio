package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //Locators
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By invalidCredentialsMessage = By.cssSelector(".oxd-alert-content-text");
    private By usernameRequired = By.xpath(" //div[input[@name='username']]/following-sibling::span");
    private By passwordRequired = By.xpath(" //div[input[@name='password']]/following-sibling::span");

    //Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //Actions
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getInvalidCredentialsMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidCredentialsMessage)).getText();
    }

    public String getUsernameRequiredMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameRequired)).getText();
    }

    public String getPasswordRequiredMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordRequired)).getText();
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("/auth/login");
    }
}



