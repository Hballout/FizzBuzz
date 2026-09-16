package events;

import elements.PromoElements;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PromoEvents {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public PromoEvents(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Wait for promo page to load")
    public void waitForPageToLoad() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PromoElements.APP_CONTENT));
    }

    @Step("Check if promo page is loaded")
    public boolean isPageLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PromoElements.APP_CONTENT) ).isDisplayed();
    }

    @Step("Check if expected text is displayed")
    public boolean isTextDisplayed(String text) {
        return !driver.findElements(
                PromoElements.textLocator(text) ).isEmpty();
    }
}