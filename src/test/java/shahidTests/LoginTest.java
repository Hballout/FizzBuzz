package shahidTests;

import base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void openShahid() {
        getDriver().get(baseUrl + "/ar");
    }
}