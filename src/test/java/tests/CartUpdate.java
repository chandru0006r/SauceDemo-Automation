package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import pages.AddtoCart;
import pages.Checkout;
import pages.CustomerInfromationPage;
import pages.LoginPage;
import pages.SelectProduct;
import utils.Base;
import utils.Reporter;

public class CartUpdate extends Base {

    @Test
    public void validateCartCheckoutFlow() throws Exception {

        ExtentTest test =
                extReports.createTest("Cart Update Flow");

        try {

            // Login
            LoginPage login = new LoginPage(driver, test);
            login.validateLogin("standard_user", "secret_sauce");

            Assert.assertEquals(
                    driver.findElement(Locators.title).getText(),
                    "Products");

            test.log(Status.PASS,
                    "Products page displayed successfully");

            // Product 1
            SelectProduct product = new SelectProduct(driver, test);
            product.selectProduct();

            AddtoCart cart = new AddtoCart(driver, test);
            cart.addtoCart();

            driver.navigate().back();

            // Product 2
            product.selectSecondProduct();

            cart.addtoCart();

            // Open Cart
            cart.clickCartIcon();

            // Remove one product
            cart.removeProduct();

            test.log(Status.PASS,
                    "One product removed from cart successfully");

            // Checkout
            Checkout checkout = new Checkout(driver, test);
            checkout.checkout();

            // Customer Information
            CustomerInfromationPage customerInfo =
                    new CustomerInfromationPage(driver, test);

            customerInfo.infromationDetails(
                    "Raja",
                    "Rajan",
                    "621716"
            );

            Assert.assertTrue(
                    driver.getCurrentUrl()
                            .contains("checkout-step-two"));

            test.log(Status.PASS,
                    "User successfully navigated to Checkout Overview Page");

            Reporter.generateReport(
                    driver,
                    test,
                    Status.PASS,
                    "Cart Update Flow completed successfully");

        } catch (Exception e) {

            Reporter.generateReport(
                    driver,
                    test,
                    Status.FAIL,
                    "Cart Update Flow Failed: " + e.getMessage());

            throw e;
        }
    }
}