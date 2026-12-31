package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PimPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //Locators
    private By pimMenu = By.xpath("//a[contains(@href,'pim/viewPimModule')]");
    private By employeeNameField = By.xpath("//div[label[text()='Employee Name']]/following-sibling::div//input");
    private By employeeIdField = By.xpath("//div[label[text()='Employee Id']]/following-sibling::div//input");
    private By supervisorNameField = By.xpath("//div[label[text()='Supervisor Name']]/following-sibling::div//input");
    private By searchButton = By.xpath("//button[normalize-space()='Search']");
    private By resultsMessage = By.xpath("//span[contains(normalize-space(),'Record') and contains(normalize-space(),'Found')]");
    private By supervisorInvalidMessage = By.xpath("//div[label[text()='Supervisor Name']]/following-sibling::span");
    private By jobTitleDropdown = By.xpath("//div[label[text()='Job Title']]/following-sibling::div//div[contains(@class,'oxd-select-text-input')]");
    private By rows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");
    private By cells = By.xpath(".//div[@role='cell']");
    private By confirmDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");
    private By cancelDeleteButton = By.xpath("//button[normalize-space()='No, Cancel']");
    private By toastMessage = By.xpath("//div[contains(@class,'oxd-toast--success')]//p[contains(@class,'oxd-text--toast-message')]");
    private By confirmDialog = By.cssSelector(".oxd-dialog-container-default");

    //Constructor
    public PimPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //Actions
    public void openPimModule() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchButton));
    }

    public void enterEmployeeName(String name) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameField));
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        field.sendKeys(name);
    }

    public void enterEmployeeId(String id) {
        driver.findElement(employeeIdField).sendKeys(id);
    }

    public void enterSupervisorName(String name) {
        driver.findElement(supervisorNameField).sendKeys(name);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public boolean waitForResultsMessage(String expected) {
        return wait.until(ExpectedConditions.textToBe(resultsMessage, expected));
    }

    public String getSupervisorInvalidMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(supervisorInvalidMessage)).getText();
    }

    public void selectJobTitle(String title) {
        driver.findElement(jobTitleDropdown).click();
        By option = By.xpath("//div[@role='option'][normalize-space()='" + title + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public List<String> getResultJobTitles() {
        List<WebElement> lignes = driver.findElements(rows);
        List<String> result = new ArrayList<>();
        for (WebElement ligne : lignes) {
            List<WebElement> collonnes = ligne.findElements(cells);
            result.add(collonnes.get(4).getText());
        }
        return result;
    }

    public void searchAndWaitForNewResults() {
        WebElement ancienneLigne = wait.until(ExpectedConditions.visibilityOfElementLocated(rows));
        clickSearch();
        wait.until(ExpectedConditions.stalenessOf(ancienneLigne));
        wait.until(ExpectedConditions.visibilityOfElementLocated(rows));
    }

    public void clickDeleteFor(String firstName) {
        By deleteIcon = By.xpath("//div[@role='row'][.//div[normalize-space()='" + firstName + "']]//i[contains(@class,'bi-trash')]");
        wait.until(ExpectedConditions.elementToBeClickable(deleteIcon)).click();
    }

    public void confirmDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
    }

    public void cancelDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelDeleteButton)).click();
    }

    public String getToastMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage)).getText();
    }

    public boolean isDialogClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(confirmDialog));
    }

    public boolean isEmployeeInList(String firstName) {
        By employeeRow = By.xpath("//div[@role='row'][.//div[normalize-space()='" + firstName + "']]");
        return !driver.findElements(employeeRow).isEmpty();
    }
}
