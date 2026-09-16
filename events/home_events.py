import allure

from elements.home_elements import HomeElements

class HomeEvents:
    def __init__(self, page):
        self.page = page

    @allure.step("Click Sign In button")
    def click_sign_in(self):
        self.page.locator(
            HomeElements.SIGN_IN_BUTTON
        ).click()