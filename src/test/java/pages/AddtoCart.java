package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class AddtoCart {
	WebDriver drive;
	ExtentTest test;

	public AddtoCart(WebDriver drive, ExtentTest test) {
		this.drive = drive;
		this.test = test;
	}

	public void addtoCart() {
		WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Locators.addToCartBtn)).click();
			test.log(Status.PASS, "Clicked 'Add to Cart' button successfully");
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to click 'Add to Cart': " + e.getMessage());
			throw e;
		}
	}

	public void clickCartIcon() {
		WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Locators.cartIcon)).click();
			test.log(Status.PASS, "Clicked on the Shopping Cart icon");
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to click Shopping Cart icon: " + e.getMessage());
			throw e;
		}
	}

	public void removeProduct() {

		try {
			drive.findElement(Locators.removeBtn).click();

			test.log(Status.PASS, "Product removed from cart successfully");

		} catch (Exception e) {

			test.log(Status.FAIL, "Failed to remove product: " + e.getMessage());

			throw e;
		}
	}

}