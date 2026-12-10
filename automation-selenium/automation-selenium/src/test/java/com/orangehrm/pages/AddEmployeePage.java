package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddEmployeePage {

    private WebDriver driver;
    private WebDriverWait wait;

    //Locators
    private By addEmployeeTab = By.linkText("Add Employee");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By saveButton = By.cssSelector("button[type='submit']");
    private By toastMessage = By.xpath("//div[contains(@class,'oxd-toast--success')]//p[contains(@class,'oxd-text--toast-message')]");
    private By createLoginToggle = By.xpath("//p[text()='Create Login Details']/following-sibling::div//span[contains(@class,'oxd-switch-input')]");
    private By usernameField = By.xpath("//div[label[normalize-space()='Username']]/following-sibling::div/input");
    private By passwordField = By.xpath("//div[label[normalize-space()='Password']]/following-sibling::div/input");
    private By confirmPasswordField = By.xpath("//div[label[normalize-space()='Confirm Password']]/following-sibling::div/input");
    private By passwordError = By.xpath("//div[label[normalize-space()='Password']]/following-sibling::span");
    private By photoInput = By.xpath("//input[@type='file']");
    private By photoError = By.xpath("//div[input[@type='file']]/following-sibling::span");
    private By firstNameError = By.xpath("//div[input[@name='firstName']]/following-sibling::span");
    private By lastNameError  = By.xpath("//div[input[@name='lastName']]/following-sibling::span");
    private By usernameError = By.xpath("//div[label[normalize-space()='Username']]/following-sibling::span");
    private By formLoader = By.cssSelector(".oxd-form-loader");

    //Constructor
    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //Actions
    public void openAddEmployee(){
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeTab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
    }

    public void clickSave(){
        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void enterFirstName(String firstName){
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName){
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public String getToastMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage)).getText();
    }

    public boolean isOnPersonalDetailsPage() {
        return wait.until(ExpectedConditions.urlContains("pim/viewPersonalDetails/empNumber"));
    }

    public void enableCreateLoginToggle(){
        wait.until(ExpectedConditions.elementToBeClickable(createLoginToggle)).click();
    }

    public void enterUsername(String UserName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(UserName);
    }

    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword){
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public String getPasswordError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
    }

    public String getUsernameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError)).getText();
    }

    public boolean staysOnAddEmployeePage() {
        return driver.getCurrentUrl().contains("pim/addEmployee");
    }

    public void uploadPhoto(String filePath){
        driver.findElement(photoInput).sendKeys(filePath);
    }

    public String getPhotoError(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(photoError)).getText();
    }
    public String getFirstNameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameError)).getText();
    }

    public String getLastNameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameError)).getText();
    }



}
