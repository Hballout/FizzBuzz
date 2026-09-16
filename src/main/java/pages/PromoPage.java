package pages;

import events.PromoEvents;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class PromoPage {
    private final WebDriver driver;
    private final String baseUrl;
    private final PromoEvents promoEvents;

    public PromoPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.promoEvents = new PromoEvents(driver);
    }

    @Step("Open promo page for language: {language}")
    public void openPromoPage(String language) {
        driver.get(
                baseUrl + "/" + language + "/hub/promo");
        promoEvents.waitForPageToLoad();
    }

    public boolean isPageLoaded() {
        return promoEvents.isPageLoaded();
    }

    public boolean isTextDisplayed(String text) {
        return promoEvents.isTextDisplayed(text);
    }
}