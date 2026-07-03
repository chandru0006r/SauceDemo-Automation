package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;

public class LoginPage {

	WebDriver drive;
	ExtentTest test;

	public LoginPage(WebDriver drive, ExtentTest test) {
		this.drive = drive;
		this.test = test;

	}

	public void validateLogin(String user, String pass) {
		WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.userName)).sendKeys(user);
			test.log(Status.INFO, "Entered Username: " + user);

			drive.findElement(Locators.password).sendKeys(pass);
			test.log(Status.INFO, "Entered Password");

			drive.findElement(Locators.loginButton).click();
			test.log(Status.INFO, "Clicked Login Button");

			WebElement titleElement = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//span[@class = 'title' and text()='Products']")));

			String pageverify = titleElement.getText();

//            Assert.assertEquals("Products", pageverify);
//            Assert.assertTrue(drive.getCurrentUrl().contains("inventory.html"), "Not on the products page!");
			test.log(Status.PASS, "Login successful. Found title: " + pageverify);
			System.out.println("The actual output is Passed");

		} catch (Exception e) {
			test.log(Status.FAIL, "Login failed or element not found: " + e.getMessage());
			throw new RuntimeException(e);

		}

	}
}