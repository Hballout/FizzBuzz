package base;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.LoginPage;
import pages.PromoPage;
import utils.ConfigReader;

public class BaseTest {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected String baseUrl;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected PromoPage promoPage;

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod
    public void setup() {
        String browser = ConfigReader.getBrowser();
        driver.set( DriverManager.createDriver(browser) );
        getDriver().manage().window().maximize();

        baseUrl = ConfigReader.getUrl();
        getDriver().get(baseUrl);

        homePage =new HomePage(getDriver(),baseUrl);
        loginPage =new LoginPage(getDriver());
        promoPage =new PromoPage(getDriver(),baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}