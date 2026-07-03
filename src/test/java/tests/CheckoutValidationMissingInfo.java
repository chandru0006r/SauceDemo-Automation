package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pages.AddtoCart;
import pages.Checkout;
import pages.CustomerInfromationPage;
import pages.LoginPage;
import pages.OverviewPage;
import pages.SelectProduct;
import utils.Base;
import utils.Reporter;

public class CheckoutValidationMissingInfo extends Base {

	@Test
	public void validateCheckoutMissingInfo() throws Exception {

		ExtentTest test = extReports.createTest("Checkout Validation With Missing Information");

		try {

			// Step 1 - Login
			LoginPage login = new LoginPage(driver, test);
			login.validateLogin("standard_user", "secret_sauce");

			// Step 2 - Add Products
			SelectProduct product = new SelectProduct(driver, test);
			product.selectProduct();

			AddtoCart cart = new AddtoCart(driver, test);
			cart.addtoCart();
			cart.clickCartIcon();

			// Step 3 - Checkout
			Checkout checkout = new Checkout(driver, test);
			checkout.checkout();

			// Step 4 - Leave First Name Empty
			CustomerInfromationPage customer = new CustomerInfromationPage(driver, test);

			customer.infromationDetails("", "Rajan", "621716");

			// Step 5 - Verify Validation Error
			String errorMessage = driver.findElement(objectRepository.Locators.errorMessage).getText();

			test.log(Status.PASS, "Validation Message Displayed: " + errorMessage);

			// Step 6 - Fill Missing First Name
			driver.findElement(objectRepository.Locators.firstName).sendKeys("Raja");

			driver.findElement(objectRepository.Locators.continueBtn).click();

			test.log(Status.PASS, "User successfully proceeded to Overview Page");

			// Step 7 - Finish Checkout
			OverviewPage overview = new OverviewPage(driver, test);
			overview.clickFinish();

			test.log(Status.PASS, "Order placed successfully");

		} catch (Exception e) {

			System.out.println("Flow interrupted: " + e.getMessage());

			Reporter.generateReport(driver, test, Status.FAIL, "Checkout Validation Failed: " + e.getMessage());

			throw e;
		}
	}
}