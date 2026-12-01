package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FormPage {

    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By EMAIL = By.name("email");
    private static final By PASSWORD = By.name("password");
    private static final By NICKNAME = By.name("nickname");
    private static final By BIRTHDAY = By.id("birthday");
    private static final By AGE = By.name("age");
    private static final By COUNTRY = By.id("country");
    private static final By LANGUAGES = By.cssSelector("select[name='languages[]']");
    private static final By BIO = By.id("bio");
    private static final By CONTACT_EMAIL = By.cssSelector("input[name='contact'][value='email']");
    private static final By EXPERIENCE = By.id("experience");
    private static final By COLOR = By.name("color");
    private static final By TERMS = By.id("terms");
    private static final By SUBMIT = By.id("submit");
    private static final By RESULT = By.id("submitted-data");

    private final WebDriver driver;

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    public FormPage open(String baseUrl) {
        driver.get(baseUrl + "/large_form");
        return this;
    }

    public FormPage fillFirstName(String value) {
        driver.findElement(FIRST_NAME).sendKeys(value);
        return this;
    }

    public FormPage fillLastName(String value) {
        driver.findElement(LAST_NAME).sendKeys(value);
        return this;
    }

    public FormPage fillEmail(String value) {
        driver.findElement(EMAIL).sendKeys(value);
        return this;
    }

    public FormPage fillPassword(String value) {
        driver.findElement(PASSWORD).sendKeys(value);
        return this;
    }

    public FormPage fillNickname(String value) {
        driver.findElement(NICKNAME).sendKeys(value);
        return this;
    }

    public FormPage fillBirthday(String value) {
        WebElement field = driver.findElement(BIRTHDAY);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];", field, value);
        return this;
    }

    public FormPage fillAge(String value) {
        driver.findElement(AGE).sendKeys(value);
        return this;
    }

    public FormPage selectCountry(String visibleText) {
        new Select(driver.findElement(COUNTRY)).selectByVisibleText(visibleText);
        return this;
    }

    public FormPage selectLanguage(String visibleText) {
        new Select(driver.findElement(LANGUAGES)).selectByVisibleText(visibleText);
        return this;
    }

    public FormPage fillBio(String value) {
        driver.findElement(BIO).sendKeys(value);
        return this;
    }

    public FormPage chooseContactByEmail() {
        driver.findElement(CONTACT_EMAIL).click();
        return this;
    }

    public FormPage checkInterest(String value) {
        driver.findElement(By.cssSelector("input.interest[value='" + value + "']")).click();
        return this;
    }

    public FormPage increaseExperience() {
        driver.findElement(EXPERIENCE).sendKeys(Keys.ARROW_RIGHT);
        return this;
    }

    public FormPage fillColor(String hex) {
        WebElement field = driver.findElement(COLOR);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];", field, hex);
        return this;
    }

    public FormPage acceptTerms() {
        driver.findElement(TERMS).click();
        return this;
    }

    public FormPage submit() {
        driver.findElement(SUBMIT).click();
        return this;
    }

    public String getResultText() {
        return driver.findElement(RESULT).getText();
    }
}