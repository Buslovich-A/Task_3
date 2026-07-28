package yandex.praktikum;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Browser {
    public WebDriver getWebDriver(String browserName) {
        switch (browserName) {
            case "chrome":
                return new ChromeDriver();
            case "yandex":
                ChromeOptions options = new ChromeOptions();
                options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");
                return new ChromeDriver(options);
        }
        return null;
    }
}