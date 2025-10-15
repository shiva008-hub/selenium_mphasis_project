package Pages_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class cart {
    WebDriver driver;

    public cart(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Elements
    @FindBy(className = "inventory_item_name")
    private WebElement cartItemName;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    // Getter for wait
    public WebElement getCartItemElement() {
        return cartItemName;
    }
       // Actions
    public String getCartItemName() {
        return cartItemName.getText();
    }

    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
    }
}