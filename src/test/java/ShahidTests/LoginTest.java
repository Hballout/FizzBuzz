package ShahidTests;

import Base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void openShahid() {
        driver.get("https://shahid.mbc.net/ar");
    }
}