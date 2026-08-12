package ShahidTests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Pages.PromoPage;
import utils.ConfigReader;
import utils.JsonReader;
import java.util.List;

public class PromoPageTest extends BaseTest {
    @Test
    public void verifyPromoPageTexts() {
        PromoPage promoPage = new PromoPage(driver);
        promoPage.openPromoPage(
                ConfigReader.getUrl() );

        Assert.assertTrue(
                promoPage.isPageLoaded(),
                "Promo page did not load" );

        List<String> texts = JsonReader.getPromoTexts();
        SoftAssert softAssert =  new SoftAssert();

        for (String text : texts) {
            softAssert.assertTrue(
                    promoPage.isTextDisplayed(text),
                    "Text not found: " + text );
        }
        softAssert.assertAll();
    }
}