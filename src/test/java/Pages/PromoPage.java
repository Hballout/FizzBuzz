package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PromoPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By appContent =
            By.cssSelector("[data-testid='app-content']");

    public PromoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15) );
    }

    public void openPromoPage(String url) {
        driver.get(url);
        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(appContent));
    }

    public boolean isTextDisplayed(String text) {
        By locator = By.xpath(
                "//*[contains(normalize-space(.),\"" +
                        text +
                        "\")]" );
        return !driver.findElements(locator).isEmpty();
    }

    public boolean isPageLoaded() {
        return !driver.findElements(appContent).isEmpty();
    }
}