package tests_package;

import base_package.Base_Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Pages_package.login;

import java.util.List;

public class Test_2 extends Base_Test {

    @Test
    public void testPrintAllLinks() {
        getTest().info("Starting Test002 - Print All Links");

        login lp = new login(getDriver());
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        List<WebElement> links = getDriver().findElements(By.tagName("a"));
        for (WebElement link : links) {
            String href = link.getText();
            System.out.println(href);
            getTest().pass("Found link: " + href);
        }

        getTest().pass("All links printed successfully");
    }
}
