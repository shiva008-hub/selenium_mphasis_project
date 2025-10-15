package Pages_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utils_package.WaitUtils;

import java.util.List;

public class inventory {
    WebDriver driver;

    public inventory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        System.out.println("Inventory page initialized");
    }

    // Elements
    @FindBy(className = "product_sort_container")
    WebElement sortDropdown;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(xpath = "(//button[text()='Add to cart'])[1]")
    WebElement firstAddToCartButton;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    // Changed from className to cssSelector to be more robust
    @FindBy(css = "div.inventory_list")
    WebElement inventoryList;

    // Getter for inventoryList to use in waits
    public WebElement getInventoryList() {
        return inventoryList;
    }

    // Actions
    public void sortProductsZToA() {
        // Wait for page inventory list to be visible
        WaitUtils.waitForElementVisible(driver, inventoryList, 15);

        // Wait for sort dropdown to be visible
        WaitUtils.waitForElementVisible(driver, sortDropdown, 10);

        Select select = new Select(sortDropdown);
        select.selectByVisibleText("Name (Z to A)");
    }

    public String getFirstProductName() {
        return productNames.get(0).getText();
    }

    public void addFirstProductToCart() {
        firstAddToCartButton.click();
    }

    public void goToCart() {
        cartIcon.click();
    }
}
