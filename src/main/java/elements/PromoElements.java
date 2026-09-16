package elements;

import org.openqa.selenium.By;

public interface PromoElements {
    By APP_CONTENT = By.cssSelector("[data-testid='app-content']");

    static By textLocator(String text) {
        return By.xpath(
                "//*[contains(normalize-space(.),\"" +
                        text +
                        "\")]");
    }
}