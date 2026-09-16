import allure
from playwright.sync_api import expect
from elements.promo_elements import PromoElements

class PromoEvents:
    def __init__(self, page):
        self.page = page

    @allure.step("Wait for Promo page to load")
    def wait_for_page(self):
        expect(
            self.page.locator(PromoElements.APP_CONTENT)
        ).to_be_visible()

    @allure.step('Verify text is visible: "{text}"')
    def verify_text_visible(self, text):
        locator = PromoElements.text_locator(text)
        expect(
            self.page.locator(locator).first
        ).to_be_visible()