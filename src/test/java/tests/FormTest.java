package tests;

import factory.WebDriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.FormPage;

import java.time.Duration;

public class FormTest {

    private static final Logger log = LogManager.getLogger(FormTest.class);

    private WebDriver driver;
    private String baseUrl;

    @BeforeEach
    public void setUp() {
        baseUrl = System.getProperty("baseUrl", "https://the-internet.herokuapp.com");
        String browser = System.getProperty("browser", "chrome");
        log.info("Стартую FormTest, браузер: {}", browser);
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
        String email = System.getProperty("email");
        String password = System.getProperty("password");
        String passwordConfirm = System.getProperty("passwordConfirm");

        if (email == null || password == null || passwordConfirm == null) {
            Assertions.fail("Задайте свойства -Demail, -Dpassword, -DpasswordConfirm");
        }

        log.info("Проверяю совпадение пароля и подтверждения");
        Assertions.assertEquals(password, passwordConfirm, "Пароль и подтверждение не совпадают");

        log.info("Заполняю форму и отправляю");
        String result = new FormPage(driver)
                .open(baseUrl)
                .fillFirstName("Иван")
                .fillLastName("Петров")
                .fillEmail(email)
                .fillPassword(password)
                .fillNickname("vanya")
                .fillBirthday("1990-08-15")
                .fillAge("33")
                .selectCountry("Germany")
                .selectLanguage("English")
                .selectLanguage("German")
                .fillBio("Люблю тестирование")
                .chooseContactByEmail()
                .checkInterest("testing")
                .checkInterest("automation")
                .increaseExperience()
                .increaseExperience()
                .increaseExperience()
                .fillColor("#ff0000")
                .acceptTerms()
                .submit()
                .getResultText();

        log.info("Проверяю вывод данных на странице");
        Assertions.assertTrue(result.contains("Иван"), "В результате нет имени");
        Assertions.assertTrue(result.contains("Петров"), "В результате нет фамилии");
        Assertions.assertTrue(result.contains(email), "В результате нет email");
        Assertions.assertTrue(result.contains("vanya"), "В результате нет никнейма");
        Assertions.assertTrue(result.contains("1990-08-15"), "В результате нет даты рождения");
        Assertions.assertTrue(result.contains("33"), "В результате нет возраста");
        Assertions.assertTrue(result.contains("de"), "В результате нет кода страны");
        Assertions.assertTrue(result.contains("English"), "В результате нет английского");
        Assertions.assertTrue(result.contains("German"), "В результате нет немецкого");
        Assertions.assertTrue(result.contains("Люблю тестирование"), "В результате нет bio");
        Assertions.assertTrue(result.contains("email"), "В результате нет способа связи");
        Assertions.assertTrue(result.contains("testing, automation"), "В результате нет интересов");
        Assertions.assertTrue(result.contains("#ff0000"), "В результате нет цвета");
        Assertions.assertTrue(result.contains("accepted"), "Условия не приняты");
        Assertions.assertFalse(result.contains(password), "Пароль виден в результатах");
    }
}