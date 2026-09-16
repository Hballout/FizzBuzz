package pages;

import events.LoginEvents;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final LoginEvents loginEvents;

    public LoginPage(WebDriver driver) {
        this.loginEvents = new LoginEvents(driver);
    }

    @Step("Login with valid credentials")
    public void login(String username, String password) {
        loginEvents.enterUsername(username);
        loginEvents.enterPassword(password);
        loginEvents.clickSignIn();
    }
}