package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class LogoutPage {
    WebDriver drive;
    ExtentTest test;

    public LogoutPage(WebDriver drive,ExtentTest test) {
        this.drive = drive;
        this.test = test;
    }

    public void validateLogout() {
        try {
            drive.findElement(Locators.burgerMenu).click();
            test.log(Status.INFO, "Clicked on the Burger Menu");

            WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
            
            drive.findElement(Locators.logoutLink).click();
            test.log(Status.PASS, "Clicked on the Logout link successfully");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Logout failed: " + e.getMessage());
            throw e;
        }
    }
}