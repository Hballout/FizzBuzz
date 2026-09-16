package elements;

import org.openqa.selenium.By;

public interface HomeElements {
    By APP_CONTENT = By.cssSelector("[data-testid='app-content']");
    By SIGN_IN_BUTTON =By.cssSelector("a[href$='/hub/login'] ");
}