package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage {

    private final WebDriver driver;

    // TODO: заменить заглушки на реальные локаторы после разведки form.html
    private final By usernameField = By.id("TODO-username");
    private final By emailField = By.id("TODO-email");
    private final By passwordField = By.id("TODO-password");
    private final By birthdayField = By.id("TODO-birthday");
    private final By languageLevelSelect = By.id("TODO-language");
    private final By submitButton = By.id("TODO-submit");
    private final By resultBlock = By.id("TODO-result");

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    public FormPage open(String baseUrl) {
        driver.get(baseUrl + "/form.html");
        return this;
    }

    public FormPage fillUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        return this;
    }

    public FormPage fillEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
        return this;
    }

    public FormPage fillPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public FormPage fillBirthday(String birthday) {
        driver.findElement(birthdayField).sendKeys(birthday);
        return this;
    }

    public FormPage selectLanguageLevel(String level) {
        // после разведки: Select select = new Select(driver.findElement(languageLevelSelect));
        // select.selectByVisibleText(level);
        return this;
    }

    public FormPage submit() {
        driver.findElement(submitButton).click();
        return this;
    }

    public String getResultText() {
        return driver.findElement(resultBlock).getText();
    }
}