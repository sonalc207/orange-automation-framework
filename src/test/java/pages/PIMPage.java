package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {

    WebDriver driver;
    WebDriverWait wait;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= LOCATORS =================

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    By employeeListMenu = By.xpath("//a[text()='Employee List']");

    By firstName = By.name("firstName");
    By middleName = By.name("middleName");
    By lastName = By.name("lastName");

    By saveBtn = By.xpath("//button[normalize-space()='Save']");
    By employeeNameSearch = By.xpath("//input[@placeholder='Type for hints...']");
    By searchBtn = By.xpath("//button[normalize-space()='Search']");

    // ================= ACTIONS =================

    public void goToPIM() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        Thread.sleep(1000);
    }

    public void clickAddEmployee() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
        Thread.sleep(1000);
    }

    public void addEmployee(String fname, String mname, String lname) throws InterruptedException {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fname);
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(middleName)).sendKeys(mname);
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(lname);
        Thread.sleep(1000);

        WebElement saveButton = wait.until(
                ExpectedConditions.elementToBeClickable(saveBtn)
        );

        // Scroll for Safari (ONLY scroll, not click)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);

        saveButton.click();

        System.out.println("Employee added");
    }

    public void goToEmployeeList() throws InterruptedException {
        System.out.println("Navigating to Employee List...");
        wait.until(ExpectedConditions.elementToBeClickable(employeeListMenu)).click();
        Thread.sleep(3000); // wait for data to load
    }

    public boolean searchEmployee(String name) throws InterruptedException {

        System.out.println("Searching Employee: " + name);

        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeNameSearch)
        );

        searchField.clear();
        Thread.sleep(500);

        searchField.sendKeys(name);
        Thread.sleep(1500);


        System.out.println("Clicking Search...");
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
        Thread.sleep(2000);

        By result = By.xpath("//div[@role='table']//div[contains(text(),'" + name + "')]");

        boolean isDisplayed = wait.until(
                ExpectedConditions.visibilityOfElementLocated(result)
        ).isDisplayed();

        System.out.println("Employee Found: " + isDisplayed);

        return isDisplayed;
    }
}