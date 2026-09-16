package elements;

import org.openqa.selenium.By;

public interface LoginElements {
    By EMAIL_INPUT = By.id("emailMobileSignIn.userName");
    By PASSWORD_INPUT = By.id("emailMobileSignIn.password");
    By SIGN_IN_BUTTON = By.cssSelector("button[type='submit']");
}