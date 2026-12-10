package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PimPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.util.List;

public class PimTest extends BaseTest {

    private PimPage pimPage;
    private AddEmployeePage addEmployeePage;

    @BeforeMethod
    public void goToEmployeeList() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("Admin", "admin123");
        pimPage = new PimPage(driver);
        pimPage.openPimModule();
    }

    @Test(description = "TC-PIM-02")
    public void searchUnknownEmployeeName() {
        pimPage.enterEmployeeName("XYZUnknown");
        pimPage.clickSearch();
        Assert.assertTrue(pimPage.waitForResultsMessage("No Records Found"));
    }

    @Test(description = "TC-PIM-04")
    public void searchUnknownEmployeeId() {
        pimPage.enterEmployeeId("999999");
        pimPage.clickSearch();
        Assert.assertTrue(pimPage.waitForResultsMessage("No Records Found"));
    }

    @Test(description = "TC-PIM-08")
    public void searchUnknownSupervisorName() {
        pimPage.enterSupervisorName("SupervisorXYZ");
        pimPage.clickSearch();
        Assert.assertEquals(pimPage.getSupervisorInvalidMessage(), "Invalid");
    }

    @Test(description = "TC-PIM-09")
    public void searchByJobTitle() {
        String jobTitle = "QA Engineer";
        pimPage.selectJobTitle(jobTitle);
        pimPage.searchAndWaitForNewResults();
        List<String> results = pimPage.getResultJobTitles();
        Assert.assertFalse(results.isEmpty(), "Aucun résultat à vérifier");
        for (String result : results) {
            Assert.assertEquals(result, jobTitle);
        }
    }

    @Test(description = "TC-PIM-15")
    public void addEmployeeWithRequiredFields() {
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName("Sofia");
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.clickSave();
        Assert.assertEquals(addEmployeePage.getToastMessage(), "Successfully Saved");
        Assert.assertTrue(addEmployeePage.isOnPersonalDetailsPage());
    }

    @DataProvider(name = "invalidPasswords")
    public Object[][] invalidPasswords() {
        return new Object[][]{
                {"TC-PIM-29", "pwd.court", "Qa2026", "Should have at least 7 characters"},
                {"TC-PIM-31", "pwd.sanschiffre", "Qatester", "Your password must contain minimum 1 number"},
                {"TC-PIM-32", "pwd.sanslettre", "20262026", "Your password must contain minimum 1 lower-case letter"}
        };
    }

    @Test(dataProvider = "invalidPasswords")
    public void addEmployeeWithInvalidPassword(String testCaseId, String username, String password, String expectedMessage) {
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName("Sofia");
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.enableCreateLoginToggle();
        addEmployeePage.enterUsername(username);
        addEmployeePage.enterPassword(password);
        addEmployeePage.enterConfirmPassword(password);
        addEmployeePage.clickSave();

        Assert.assertEquals(addEmployeePage.getPasswordError(), expectedMessage, testCaseId + " : message inattendu");
        Assert.assertTrue(addEmployeePage.staysOnAddEmployeePage(), testCaseId + " : l'employé a été créé");
    }

    @Test(description = "TC-PIM-20")
    public void addEmployeeWithInvalidPhoto() {
        String filePath = new File("test-photo.pdf").getAbsolutePath();
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName("Sofia");
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.uploadPhoto(filePath);

        Assert.assertEquals(addEmployeePage.getPhotoError(), "File type not allowed");
    }

    @Test(description = "TC-PIM-33")
    public void deleteEmployee() {
        String firstName = "Qatest" + System.currentTimeMillis();

        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName(firstName);
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.clickSave();
        Assert.assertEquals(addEmployeePage.getToastMessage(), "Successfully Saved");
        Assert.assertTrue(addEmployeePage.isOnPersonalDetailsPage());

        pimPage.openPimModule();
        pimPage.enterEmployeeName(firstName);
        pimPage.searchAndWaitForNewResults();

        pimPage.clickDeleteFor(firstName);
        pimPage.confirmDelete();
        Assert.assertEquals(pimPage.getToastMessage(), "Successfully Deleted");

        pimPage.enterEmployeeName(firstName);
        pimPage.clickSearch();
        Assert.assertTrue(pimPage.waitForResultsMessage("No Records Found"));
    }

    @Test(description = "TC-PIM-34")
    public void cancelDeleteEmployee() {
        String firstName = "Qatest" + System.currentTimeMillis();
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName(firstName);
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.clickSave();
        Assert.assertEquals(addEmployeePage.getToastMessage(), "Successfully Saved");
        Assert.assertTrue(addEmployeePage.isOnPersonalDetailsPage());

        pimPage.openPimModule();
        pimPage.enterEmployeeName(firstName);
        pimPage.searchAndWaitForNewResults();

        pimPage.clickDeleteFor(firstName);
        pimPage.cancelDelete();
        Assert.assertTrue(pimPage.isDialogClosed());
        Assert.assertTrue(pimPage.isEmployeeInList(firstName), "L'employé a disparu de la liste");
    }

    @DataProvider(name = "requiredFields")
    public Object[][] requiredFields() {
        return new Object[][]{
                {"TC-PIM-22", "", "Qatest", true, false},
                {"TC-PIM-23", "Sofia", "", false, true},
                {"TC-PIM-24", "", "", true, true}
        };
    }

    @Test(dataProvider = "requiredFields")
    public void addEmployeeWithEmptyNames(String testCaseId, String firstName, String lastName,
                                          boolean firstRequired, boolean lastRequired) {
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName(firstName);
        addEmployeePage.enterLastName(lastName);
        addEmployeePage.clickSave();

        if (firstRequired) {
            Assert.assertEquals(addEmployeePage.getFirstNameError(), "Required", testCaseId + " : First Name");
        }
        if (lastRequired) {
            Assert.assertEquals(addEmployeePage.getLastNameError(), "Required", testCaseId + " : Last Name");
        }
        Assert.assertTrue(addEmployeePage.staysOnAddEmployeePage(), testCaseId + " : l'employé a été créé");
    }

    @DataProvider(name = "usernameLengths")
    public Object[][] usernameLengths() {
        String stamp = String.valueOf(System.currentTimeMillis());
        return new Object[][]{
                {"TC-PIM-35", "sam1", false},                                   // 4 : sous la limite
                {"TC-PIM-36", "u" + stamp.substring(stamp.length() - 4), true}, // 5 : à la limite
                {"TC-PIM-37", "u" + stamp.substring(stamp.length() - 5), true}  // 6 : au-dessus
        };
    }

    @Test(dataProvider = "usernameLengths")
    public void addEmployeeUsernameLength(String testCaseId, String username, boolean accepted) {
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterFirstName("Sofia");
        addEmployeePage.enterLastName("Qatest");
        addEmployeePage.enableCreateLoginToggle();
        addEmployeePage.enterUsername(username);
        addEmployeePage.enterPassword("Qatest@2026");
        addEmployeePage.enterConfirmPassword("Qatest@2026");
        addEmployeePage.clickSave();

        if (accepted) {
            Assert.assertEquals(addEmployeePage.getToastMessage(), "Successfully Saved", testCaseId);
            Assert.assertTrue(addEmployeePage.isOnPersonalDetailsPage(), testCaseId);
        } else {
            Assert.assertEquals(addEmployeePage.getUsernameError(), "Should be at least 5 characters", testCaseId);
            Assert.assertTrue(addEmployeePage.staysOnAddEmployeePage(), testCaseId);
        }
    }
}
