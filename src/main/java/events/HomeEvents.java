package events;

import elements.HomeElements;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomeEvents {
    private final WebDriverWait wait;
    private final WebDriver driver;

    public HomeEvents(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20) );
        this.driver = driver;
    }

    @Step("Wait for home page to load")
    public void waitForHomePage() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        HomeElements.APP_CONTENT));
    }

    @Step("Check if home page is loaded")
    public boolean isHomePageLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        HomeElements.APP_CONTENT) ).isDisplayed();
    }
    @Step("Click Sign In button")
    public void clickSignIn() {

        wait.until(driver ->
                driver.findElements(HomeElements.SIGN_IN_BUTTON)
                        .stream()
                        .anyMatch(element -> element.isDisplayed()
                                && element.isEnabled())
        );

        driver.findElements(HomeElements.SIGN_IN_BUTTON)
                .stream()
                .filter(element ->
                        element.isDisplayed()
                                && element.isEnabled())
                .findFirst()
                .orElseThrow()
                .click();
    }
}