package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class CustomerInfromationPage {

    WebDriver drive;
    ExtentTest test;

    public CustomerInfromationPage(WebDriver drive, ExtentTest test) {
        this.drive = drive;
        this.test = test;
    }

    public void infromationDetails(String firstName, String lastName, String zipCode) {

        try {

            drive.findElement(Locators.firstName).sendKeys(firstName);
            test.log(Status.INFO, "Entered First Name: " + firstName);

            drive.findElement(Locators.lastName).sendKeys(lastName);
            test.log(Status.INFO, "Entered Last Name: " + lastName);

            drive.findElement(Locators.postalCode).sendKeys(zipCode);
            test.log(Status.INFO, "Entered Postal Code: " + zipCode);

            drive.findElement(Locators.continueBtn).click();
            test.log(Status.PASS, "Clicked 'Continue' button successfully");

        } catch (Exception e) {

            test.log(Status.FAIL,
                    "Failed to complete Customer Information: " + e.getMessage());

            throw e;
        }
    }

    // Get validation error message
    public String getErrorMessage() {

        String errorText = drive.findElement(Locators.errorMessage).getText();

        test.log(Status.INFO, "Validation Error Displayed: " + errorText);

        return errorText;
    }

    // Enter missing first name and continue
    public void enterMissingFirstName(String firstName) {

        drive.findElement(Locators.firstName).sendKeys(firstName);

        test.log(Status.INFO,
                "Entered missing First Name: " + firstName);

        drive.findElement(Locators.continueBtn).click();

        test.log(Status.PASS,
                "Clicked Continue after entering missing First Name");
    }
}