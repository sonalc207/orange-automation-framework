package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PIMPage;
import utils.ScreenshotUtil;

public class EmployeeTest extends BaseTest {

    @Test
    public void addEmployeeTest() throws InterruptedException {

        // Login
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        // Navigate to PIM
        PIMPage pim = new PIMPage(driver);
        pim.goToPIM();
        
        //Click Add Employee
        pim.clickAddEmployee();

        //Add Employee
        String firstName = "Sonal";
        String middleName = "Sunil";
        String lastName = "Chavan";

        pim.addEmployee(firstName, middleName, lastName);
        Thread.sleep(3000); // allow system to save employee
        
        //Go to Employee List
        pim.goToEmployeeList();
        
                
        // Search Employee
        boolean isFound = pim.searchEmployee(firstName);
        
        
       
        // Simple validation (URL contains addEmployee or view page)
        Assert.assertTrue(driver.getCurrentUrl().contains("pim"),
                "Employee creation failed");

        System.out.println("Employee Test Passed");
        
       // Validate
        Assert.assertTrue(isFound, "Employee not found!");

        System.out.println("Employee Verified Successfully");
    }


@AfterMethod
public void tearDown(ITestResult result) {

    if (result.getStatus() == ITestResult.FAILURE) {
        ScreenshotUtil.captureScreenshot(driver, result.getName());
    }

    driver.quit();
}
}



