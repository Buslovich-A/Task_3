package yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;

    // Поле "Имя"
    private By nameField = By.xpath("(//fieldset[contains(@class, 'Auth_fieldset')])[1]//input[contains(@class, 'input__textfield') and @name='name']");
    // Поле "Email"
    private By emailField = By.xpath("(//fieldset[contains(@class, 'Auth_fieldset')])[2]//input[contains(@class, 'input__textfield') and @name='name']");
    // Поле "Пароль"
    private By passwordField = By.xpath(".//input[contains(@class, 'input__textfield') and @name='Пароль']");
    // Кнопка "Зарегистрироваться"
    private By registerButton = By.xpath(".//button[contains(@class, 'button_button_type_primary') and text()='Зарегистрироваться']");
    // Кнопка "Войти"
    private By loginLink = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Войти']");
    // Ошибка "Некорректный пароль"
    private By incorrectPasswordMessage = By.xpath(".//p[contains(@class, 'input__error') and text()='Некорректный пароль']");


    // Конструктор класса
    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }

    @Step("Ввод имени")
    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Ввод email")
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввод пароля")
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке Зарегистрироваться")
    public void clickRegisterButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Клик по ссылке Войти")
    public void clickLoginLink() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    @Step("Проверка сообщения Некорректный пароль")
    public String getIncorrectPasswordMessageText() {
        return new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordMessage)).getText();
    }

}