package shahidTests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.PromoPage;
import utils.JsonReader;
import java.util.List;

public class PromoPageTest extends BaseTest {

    @Test (
            description = "Verify that the promo page loads successfully and displays the expected texts for each language"
    )
    @Parameters("language")
    @Description("Verify that the promo page loads successfully and displays the expected texts for each language")
    public void verifyPromoPage(String language) {
        promoPage.openPromoPage(language);

        Assert.assertTrue(
                promoPage.isPageLoaded(),
                "Promo page did not load for language: " + language);

        List<String> expectedTexts = JsonReader.getPromoTexts(language);

        Assert.assertFalse(expectedTexts.isEmpty(),
                "No test data found for language: " + language);

        SoftAssert softAssert = new SoftAssert();

        for (String text : expectedTexts) {
            softAssert.assertTrue(
                    promoPage.isTextDisplayed(text),
                    "Text not found: " + text
                            + " | Language: " + language);
        }
        softAssert.assertAll();
    }
}