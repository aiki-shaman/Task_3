package praktikum.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserFactory {

    public WebDriver getDriver() {
        String browser = System.getProperty("browser", "chrome");

        if (browser.equals("yandex")) {
            ChromeOptions options = new ChromeOptions();
            String yandexPath = System.getProperty("yandex.path");

            if (yandexPath != null) {
                options.setBinary(yandexPath);
            }

            return new ChromeDriver(options);
        }

        return new ChromeDriver();
    }
}