package tests_package;

import Pages_package.*;
import base_package.Base_Test;
import utils_package.ExcelUtils;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class Test_1 extends Base_Test {

    @Test
    public void testLoginAndCheckoutFlow() throws InterruptedException {
        getTest().info("Starting Test001 - Login and Checkout Flow");

        // Step 1: Read credentials from Excel
        String filePath = System.getProperty("user.dir") + "/src/test/Book.xlsx";
        List<String[]> credentials = ExcelUtils.getAllCredentials(filePath);

        // Pick a random credential
        Random random = new Random();
        String[] creds = credentials.get(random.nextInt(credentials.size()));

        login loginPage = new login(getDriver());
        loginPage.login(creds[0], creds[1]);
        getTest().pass("Logged in using random Excel credentials: " + creds[0]);

        // Step 2: Sort products Z to A
        inventory inventoryPage = new inventory(getDriver());

        // Wait for inventory page to load by waiting for URL and inventory list element visibility
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        wait.until(ExpectedConditions.visibilityOf(inventoryPage.getInventoryList()));

        inventoryPage.sortProductsZToA();
        String firstProduct = inventoryPage.getFirstProductName();
        inventoryPage.addFirstProductToCart();
        inventoryPage.goToCart();
        getTest().pass("Sorted products Z to A and added first product to cart");

        // Step 3: Validate cart
        cart cartPage = new cart(getDriver());
        wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(cartPage.getCartItemElement()));
        String cartItem = cartPage.getCartItemName();
        Assert.assertEquals(cartItem, firstProduct, "Cart item does not match selected product");
        getTest().pass("Validated cart item matches selected product");

        // Step 4: Checkout
        cartPage.clickCheckout();
        checkout checkoutPage = new checkout(getDriver());
        checkoutPage.enterCheckoutInfo("Shiva", "Reddy", "411001");
        checkoutPage.clickFinish();
        getTest().pass("Entered checkout info and clicked finish");

        // Step 5: Validate success message
        String message = checkoutPage.getSuccessMessage();
        Assert.assertEquals(message, "Thank you for your order!");
        getTest().pass("Order placed successfully and message validated");
    }
}
