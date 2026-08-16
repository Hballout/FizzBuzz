package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private String baseUrl;
    private WebDriverWait wait;

    @FindBy(id = "emailMobileSignIn.userName")
    private WebElement emailInput;

    @FindBy(id = "emailMobileSignIn.password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement signInButton;

    public LoginPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20) );

        PageFactory.initElements(driver, this);
    }

    public void openLoginPage() {
        driver.get(baseUrl + "/en/hub/login");

        wait.until( ExpectedConditions.visibilityOf(emailInput));
    }

    public void login(String username, String password) {
        wait.until(
                ExpectedConditions.elementToBeClickable(emailInput)
        );

        emailInput.clear();
        emailInput.sendKeys(username);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        wait.until(
                ExpectedConditions.elementToBeClickable(signInButton)
        ).click();
    }
}