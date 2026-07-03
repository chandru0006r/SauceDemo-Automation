package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class Checkout {
    WebDriver drive;
    ExtentTest test;

    public Checkout(WebDriver drive,ExtentTest test) {
        this.drive = drive;
        this.test = test;
    }

    public void checkout() {
        try {
            drive.findElement(Locators.checkoutBtn).click();
            test.log(Status.PASS, "Clicked the 'Checkout' button successfully.");
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to click 'Checkout' button: " + e.getMessage());
            throw e;
        }
    }
}