package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.cssSelector("button[type='submit']");

    // Login Method
    public void login(String user, String pass) throws InterruptedException {

        WebElement userField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(username)
        );

        System.out.println("Entering username...");
        userField.sendKeys(user);
        Thread.sleep(1000);  // ⏱ pause

        WebElement passField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(password)
        );

        System.out.println("Entering password...");
        passField.sendKeys(pass);
        Thread.sleep(1000);  // ⏱ pause

        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(loginBtn)
        );

        System.out.println("Clicking login button...");
        Thread.sleep(1000);  // ⏱ pause before click

        loginButton.click();

        System.out.println("Login attempted");
    }
}