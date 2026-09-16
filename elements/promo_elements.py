class PromoElements:
    APP_CONTENT = "[data-testid='app-content']"
    @staticmethod
    def text_locator(text):
        return f'//*[contains(normalize-space(.), "{text}")]'