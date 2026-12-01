package tests;

import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.FormPage;

import java.time.Duration;

public class FormTest {

    private WebDriver driver;

    private String baseUrl;

    @BeforeEach
    public void setUp() {
        baseUrl = System.getProperty("baseUrl", "https://otus.home.kartushin.su");
        String browser = System.getProperty("browser", "chrome");

        driver = WebDriverFactory.create(browser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void formAcceptsDataAndShowsItAfterSubmit() {
        FormPage formPage = new FormPage(driver);

        String result = formPage
                .open(baseUrl)
                .fillUsername("Иван")
                .fillEmail("ivan@test.ru")
                .fillPassword("Test1234")
                .fillBirthday("15.08.1990")
                .selectLanguageLevel("Средний")
                .submit()
                .getResultText();

        Assertions.assertTrue(result.contains("Иван"), "В результате нет имени");
        Assertions.assertTrue(result.contains("ivan@test.ru"), "В результате нет email");
    }
}