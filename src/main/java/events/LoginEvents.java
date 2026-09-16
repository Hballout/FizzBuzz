package events;

import elements.LoginElements;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginEvents {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginEvents(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Enter username")
    public void enterUsername(String username) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        LoginElements.EMAIL_INPUT
                ) ).sendKeys(username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        LoginElements.PASSWORD_INPUT
                ) ).sendKeys(password);
    }

    @Step("Click sign in button")
    public void clickSignIn() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        LoginElements.SIGN_IN_BUTTON
                ) ).click();
    }
}