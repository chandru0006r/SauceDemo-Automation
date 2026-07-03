package objectRepository;

import org.openqa.selenium.By;

public class Locators {

    public static By userName = By.id("user-name");
    public static By password = By.id("password");
    public static By loginButton = By.id("login-button");
    public static By title = By.xpath("//span[@class='title' and text()='Products']");

    public static By productLink = By.id("item_5_title_link");

    public static By addToCartBtn = By.id("add-to-cart");
    public static By cartIcon = By.id("shopping_cart_container");

    public static By checkoutBtn = By.id("checkout");

    public static By firstName = By.id("first-name");
    public static By lastName = By.id("last-name");
    public static By postalCode = By.id("postal-code");
    public static By continueBtn = By.id("continue");

    // ADDED - Validation Error Message
    public static By errorMessage = By.cssSelector("h3[data-test='error']");

    // ADDED - Order Success Confirmation
    public static By orderSuccessMessage = By.cssSelector(".complete-header");

    public static By finishBtn = By.cssSelector("#finish");

    public static By burgerMenu = By.id("react-burger-menu-btn");
    public static By logoutLink = By.id("logout_sidebar_link");
}
