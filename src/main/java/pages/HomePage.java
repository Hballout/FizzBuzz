package pages;

import events.HomeEvents;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;
    private final String baseUrl;
    private final HomeEvents homeEvents;

    public HomePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.homeEvents = new HomeEvents(driver);
    }

    @Step("Open home page for language: {language}")
    public void openHomePage(String language) {
        driver.get(baseUrl + "/" + language);
        homeEvents.waitForHomePage();
    }
    public boolean isHomePageLoaded() {
        return homeEvents.isHomePageLoaded();
    }

    @Step("Go to login page")
    public void goToLoginPage(){
        homeEvents.clickSignIn();
    }
}