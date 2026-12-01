package factory;

import enums.WebDriverName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WebDriverFactory {

    private static final Logger log = LogManager.getLogger(WebDriverFactory.class);

    public static WebDriver create(String browser) {
        log.info("Создаю браузер: {}", browser);

        WebDriverName name;
        try {
            name = WebDriverName.valueOf(browser.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            log.error("Неизвестный браузер: {}", browser);
            throw new IllegalArgumentException(
                    "Неизвестный браузер: " + browser + ". Доступны: CHROME, FIREFOX", e);
        }

        return switch (name) {
            case CHROME -> new ChromeDriver();
            case FIREFOX -> new FirefoxDriver();
        };
    }
}