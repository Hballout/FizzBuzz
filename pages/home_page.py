import allure
from playwright.sync_api import Page
from utils.config_reader import ConfigReader
from events.home_events import HomeEvents

class HomePage:
    def __init__(self, page: Page):
        self.page = page
        self.events = HomeEvents(page)

    @allure.step("Open Shahid Home Page")
    def open(self):
        url = ConfigReader.get_base_url()
        self.page.goto(url)

    def click_sign_in(self):
        self.events.click_sign_in()