package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PromoPage {
    private WebDriver driver;
    private String baseUrl;
    private WebDriverWait wait;

    @FindBy(css = "[data-testid='app-content']")
    private WebElement appContent;

    public PromoPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15)
                );
        PageFactory.initElements(driver, this);
    }
    public void openPromoPage(String language) {
        driver.get(baseUrl + "/" + language + "/hub/promo" );
        wait.until(
                ExpectedConditions.visibilityOf(appContent));
    }
    public boolean isPageLoaded() {
        return appContent.isDisplayed();
    }
    public boolean isTextDisplayed(String text) {
        By locator = By.xpath(
                "//*[contains(normalize-space(.),\"" +
                        text +
                        "\")]");
        return !driver.findElements(locator).isEmpty();
    }
}