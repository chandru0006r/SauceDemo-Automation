package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import pages.AddtoCart;
import pages.Checkout;
import pages.CustomerInfromationPage;
import pages.LoginPage;
import pages.LogoutPage;
import pages.OverviewPage;
import pages.SelectProduct;
import utils.Base;
import utils.Reporter;

public class PlaceOrder extends Base {

    @Test
    public void testPlaceOrderFlow() throws Exception {
        ExtentTest test = extReports.createTest("End to End Place Order Flow");

        try {
            LoginPage login = new LoginPage(driver,test);
            login.validateLogin("standard_user", "secret_sauce");

            SelectProduct product = new SelectProduct(driver,test);
            product.selectProduct();

            AddtoCart addtheProduct = new AddtoCart(driver,test);
            addtheProduct.addtoCart();
            addtheProduct.clickCartIcon();
            
            Checkout checkout = new Checkout(driver,test);
            checkout.checkout();
            
            CustomerInfromationPage cusDetails = new CustomerInfromationPage(driver,test);
            cusDetails.infromationDetails("Raja", "Rajan", "621716");
            
            OverviewPage overview = new OverviewPage(driver,test);
            overview.clickFinish();
            
            LogoutPage logout = new LogoutPage(driver,test);
            logout.validateLogout();

        } catch (Exception e) {
            System.out.println("Flow interrupted: " + e.getMessage());
            Reporter.generateReport(driver, test, com.aventstack.extentreports.Status.FAIL, "Order Flow Failed: " + e.getMessage());
            throw e; 
        }
    }
}