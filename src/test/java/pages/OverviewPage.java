package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class OverviewPage {
    WebDriver drive;
    ExtentTest test;
    public OverviewPage(WebDriver drive,ExtentTest test) {
        this.drive = drive;
        this.test = test;
        
    }

    public void clickFinish() {
        try {
            drive.findElement(Locators.finishBtn).click();
            test.log(Status.PASS, "Clicked the 'Finish' button. Order placement complete.");
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to click 'Finish' button: " + e.getMessage());
            throw e;
        }
    }
}