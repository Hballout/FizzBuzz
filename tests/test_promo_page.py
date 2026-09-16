import allure
import pytest

from pages.promo_page import PromoPage
from utils.json_reader import JsonReader

promo_data = JsonReader.read_json(
    "resources/testData/promoData.json")

languages = [
    (item["language"], item["texts"])
    for item in promo_data["languages"] ]

@allure.title("Promo Page Test - {language}")
@allure.description("Verify that all expected promo page texts are visible")
@pytest.mark.parametrize(
    "language,texts",
    languages)
@pytest.mark.regression
def test_promo_page(page, language, texts):
    promo_page = PromoPage(page)
    promo_page.open(language)

    for text in texts:
        promo_page.verify_text_visible(text)