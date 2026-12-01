package tests;

import factory.WebDriverFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverTest {

    @Test
    public void createChromeByLowerCaseName() {
        WebDriver driver = WebDriverFactory.create("chrome");

        Assertions.assertInstanceOf(ChromeDriver.class, driver);
        driver.quit();
    }

    @Test
    public void createChromeByUpperCaseName() {
        WebDriver driver = WebDriverFactory.create("CHROME");

        Assertions.assertInstanceOf(ChromeDriver.class, driver);
        driver.quit();
    }

    @Test
    public void createFirefox() {
        WebDriver driver = WebDriverFactory.create("firefox");

        Assertions.assertInstanceOf(FirefoxDriver.class, driver);
        driver.quit();
    }

    @Test
    public void unknownBrowserFailsWithMessage() {
        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> WebDriverFactory.create("safari"));

        Assertions.assertTrue(ex.getMessage().contains("Неизвестный браузер"),
                "Сообщение об ошибке не содержит ожидаемый текст: " + ex.getMessage());
    }
}