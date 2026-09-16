import allure
from playwright.sync_api import Page
from utils.config_reader import ConfigReader
from events.promo_events import PromoEvents

class PromoPage:
    def __init__(self, page: Page):
        self.page = page
        self.events = PromoEvents(page)

    @allure.step("Open Promo Page for language: {language}")
    def open(self, language):
        base_url = ConfigReader.get_base_url()

        self.page.goto(
            f"{base_url}/{language}/hub/promo"
        )
        self.events.wait_for_page()

    def verify_text_visible(self, text):
        self.events.verify_text_visible(text)