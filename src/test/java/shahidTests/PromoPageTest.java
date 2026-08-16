package shahidTests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.PromoPage;
import utils.JsonReader;
import java.util.List;

public class PromoPageTest extends BaseTest {
    @Test
    @Parameters("language")
    public void verifyPromoPageTexts(String language) {
        PromoPage promoPage =
                new PromoPage(getDriver(), baseUrl);

        promoPage.openPromoPage(language);
        Assert.assertTrue(
                promoPage.isPageLoaded(),
                "Promo page did not load for language: " + language
        );

        List<String> texts = JsonReader.getPromoTexts(language);

        SoftAssert softAssert = new SoftAssert();

        for (String text : texts) {
            softAssert.assertTrue(
                    promoPage.isTextDisplayed(text),
                    "Text not found for language "
                            + language
                            + ": "
                            + text);
        }
        softAssert.assertAll();
    }
}