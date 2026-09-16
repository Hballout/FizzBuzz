package shahidTests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.JsonReader;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @Test(description = "Verify that the user can login using valid credentials")
    @Description("Verify that the user can login using valid credentials")
    public void loginWithValidCredentials() {
        homePage.openHomePage("en");
        homePage.goToLoginPage();
        loginPage.login(
                JsonReader.getLoginUsername(),
                JsonReader.getLoginPassword() );
        //Assert.fail("test allure screenshot");
    }
}