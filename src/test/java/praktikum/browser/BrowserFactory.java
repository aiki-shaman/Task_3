package praktikum.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class BrowserFactory {

    public WebDriver getDriver() {
        String browser = System.getProperty("browser", "chrome");

        if (browser.equals("chrome")) {
            return new ChromeDriver();
        }

        if (browser.equals("yandex")) {
            ChromeOptions options = new ChromeOptions();

            String yandexPath = System.getProperty("yandex.path");

            if (yandexPath == null) {
                yandexPath = System.getenv("LOCALAPPDATA")
                        + "\\Yandex\\YandexBrowser\\Application\\browser.exe";
            }

            File yandexBrowser = new File(yandexPath);

            if (!yandexBrowser.exists()) {
                throw new IllegalArgumentException(
                        "Yandex Browser not found: " + yandexPath
                );
            }

            options.setBinary(yandexPath);

            return new ChromeDriver(options);
        }

        throw new IllegalArgumentException("Unknown browser: " + browser);
    }
}