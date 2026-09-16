import allure
from playwright.sync_api import TimeoutError
from elements.login_elements import LoginElements


class LoginEvents:

    def __init__(self, page):
        self.page = page

    @allure.step("Enter email")
    def enter_email(self, email):
        self.page.locator(
            LoginElements.EMAIL_INPUT
        ).fill(email)

    @allure.step("Enter password")
    def enter_password(self, password):
        self.page.locator(
            LoginElements.PASSWORD_INPUT
        ).fill(password)

    @allure.step("Click login button")
    def click_login(self):
        self.page.locator(
            LoginElements.SIGN_IN_BUTTON
        ).click()

    @allure.step("Retry login if unusual activity message appears")
    def retry_login_if_needed(self):
        unusual_activity_message = self.page.get_by_text("WEB")

        try:
            unusual_activity_message.wait_for(
                state="visible",
                timeout=5000
            )

            self.click_login()
        except TimeoutError:   pass