package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverManager {
    public static WebDriver createDriver(String browser) {

        switch (browser.toLowerCase()) {
            case "chrome": return new ChromeDriver(getChromeOptions());
            case "edge": return new EdgeDriver(getEdgeOptions());
            case "firefox": return new FirefoxDriver(getFirefoxOptions());

            default: throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        options.setBinary("/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");
        return options;
    }

    private static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();

        options.setBinary("/Applications/Microsoft Edge.app/Contents/MacOS/Microsoft Edge");
        return options;
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();

        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        return options;
    }
}