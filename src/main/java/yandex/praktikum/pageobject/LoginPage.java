package yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    // Поле "Email"
    private By emailField = By.xpath(".//input[contains(@class, 'input__textfield') and @name='name']");
    // Поле "Пароль"
    private By passwordField = By.xpath(".//input[contains(@class, 'input__textfield') and @name='Пароль']");
    // Кнопка "Войти"
    private By loginButton = By.xpath(".//button[contains(@class, 'button_button_type_primary') and text()='Войти']");
    // Кнопка "Зарегистрироваться"
    private By registerLink = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Зарегистрироваться']");
    // Кнопка "Восстановить пароль"
    private By passwordRecoveryButton = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Восстановить пароль']");

    // Конструктор класса
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    @Step("Ввод email")
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввод пароля")
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Клик по ссылке Зарегистрироваться")
    public void clickRegisterLink() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
            .until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    @Step("Клик по ссылке Восстановить пароль")
    public void clickPasswordRecoveryButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(passwordRecoveryButton)).click();
    }

    @Step("Проверка отображение формы логина")
    public String getLoginButtonText() {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(loginButton)).getText();
    }

}