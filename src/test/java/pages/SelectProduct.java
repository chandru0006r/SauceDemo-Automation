package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class SelectProduct {
    WebDriver drive;
    ExtentTest test;
    
    public SelectProduct(WebDriver drive, ExtentTest test) {
        this.drive = drive;
        this.test = test;
    }

    public void selectProduct() {
        WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));
        
        try {
            WebElement select = wait.until(ExpectedConditions.elementToBeClickable(Locators.productLink));
            
            String productName = select.getText();
            test.log(Status.INFO, "Product found: " + productName);
            
            select.click();
            
            test.log(Status.INFO, "Selected product: " + productName);
            test.log(Status.PASS, "Successfully clicked on the product link.");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to select product: " + e.getMessage());
            throw e;
        }
    }
    

public void selectSecondProduct() {

    drive.findElement(Locators.secondProduct).click();

    test.log(Status.PASS,
            "Second product selected successfully");
}

}