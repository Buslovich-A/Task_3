package yandex.praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // Поле "Email"
    private By emailField = By.xpath(".//input[contains(@class, 'input__textfield') and @name='name']");
    // Поле "Пароль"
    private By passwordField = By.xpath(".//input[contains(@class, 'input__textfield') and @name='Пароль']");
    // Кнопка "Войти"
    private By loginButton = By.xpath(".//button[contains(@class, 'button_button_type_primary') and text()='Войти']");
    // Кнопка "Зарегистрироваться"
    private By registerButton = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Зарегистрироваться']");
    // Кнопка "Восстановить пароль"
    private By passwordRecoveryButton = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Восстановить пароль']");

    // Конструктор класса LoginPage
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    // Методы для элементов страницы логина
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    public void clickPasswordRecoveryButton() {
        driver.findElement(passwordRecoveryButton).click();
    }

}