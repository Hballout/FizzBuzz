import re

import allure
from playwright.sync_api import Page, expect
from events.login_events import LoginEvents


class LoginPage:

    def __init__(self, page: Page):
        self.page = page
        self.events = LoginEvents(page)

    @allure.step("Login with valid credentials")
    def login(self, email, password):
        self.events.enter_email(email)
        self.events.enter_password(password)
        self.events.click_login()
        self.events.retry_login_if_needed()

    @allure.step("Verify Login Success")
    def verify_login_success(self):
        expect(self.page).not_to_have_url(
            re.compile(r".*/hub/login.*"),
            timeout=15000
        )