package shahidTests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.JsonReader;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {

        LoginPage loginPage =
                new LoginPage(getDriver(), baseUrl);

        loginPage.openLoginPage();

        loginPage.login(
                JsonReader.getLoginUsername(),
                JsonReader.getLoginPassword()
        );
    }
}