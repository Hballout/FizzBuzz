import os
import pytest
import allure
from utils.config_reader import ConfigReader

def pytest_sessionstart(session):
    config = ConfigReader.read_config()
    environment = config["environment"]
    browser = session.config.getoption("--browser")
    os.makedirs("allure-results", exist_ok=True)
    with open(   "allure-results/environment.properties", "w"  ) as file:
        file.write(f"Environment={environment}\n")
        file.write(f"Browser={browser}\n")

@pytest.hookimpl(hookwrapper=True)
def pytest_runtest_makereport(item, call):
    outcome = yield
    report = outcome.get_result()

    if report.when == "call" and report.failed:
        page = item.funcargs.get("page")
        if page:
            screenshot = page.screenshot(
                full_page=True )
            allure.attach(
                screenshot,
                name="Failure Screenshot",
                attachment_type=allure.attachment_type.PNG)