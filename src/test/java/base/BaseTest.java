package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {
    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();
    protected String baseUrl;

    protected WebDriver getDriver() {
        return driver.get();
    }
    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.setBinary(
                "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");

        driver.set(
                new ChromeDriver(options));

        getDriver().manage().window().maximize();
        baseUrl = ConfigReader.getUrl();

        getDriver().get(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}