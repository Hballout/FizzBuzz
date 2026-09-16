import allure
import pytest

from pages.home_page import HomePage
from pages.login_page import LoginPage
from utils.json_reader import JsonReader

@allure.title("Login Test")
@allure.description("Verify that the user can login successfully")
@pytest.mark.smoke
@pytest.mark.regression
def test_login(page):
    data = JsonReader.read_json(
        "resources/testData/loginData.json")

    home_page = HomePage(page)
    login_page = LoginPage(page)

    home_page.open()
    home_page.click_sign_in()
    login_page.login(
        data["email"],
        data["password"]
    )

    login_page.verify_login_success()