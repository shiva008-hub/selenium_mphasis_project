package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils_package.ExtentManager;

import java.time.Duration;

public class Base_Test {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }

    public ExtentTest getTest() {
        return test.get();
    }

    @BeforeSuite
    public void setupReport() {
        System.out.println("Setting up Extent Report...");
        extent = ExtentManager.createInstance("test-output/ExtentReport.html");
    }

    @BeforeClass
    public void setupBrowser() {
        System.out.println("Launching Firefox browser...");
        WebDriver webDriver = new FirefoxDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webDriver.manage().window().maximize();
        webDriver.get("https://www.saucedemo.com/");
        driver.set(webDriver);
    }

    @BeforeMethod
    public void beforeMethod() {
        test.set(extent.createTest(getClass().getSimpleName()));
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        System.out.println("Closing browser...");
        if (driver.get() != null) {
            try {
                driver.get().quit();
                System.out.println("Browser closed successfully.");
            } catch (Exception e) {
                System.out.println("Exception during driver.quit(): " + e.getMessage());
            } finally {
                driver.remove();
            }
        } else {
            System.out.println("Driver was null, no browser to close.");
        }
    }

    @AfterSuite
    public void tearDownReport() {
        System.out.println("Flushing Extent Report...");
        if (extent != null) {
            extent.flush();
        }
    }
}
