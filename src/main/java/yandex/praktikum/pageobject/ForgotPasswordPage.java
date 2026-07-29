package yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {
    private WebDriver driver;

    // Поле "Email"
    private By emailField = By.xpath("(//fieldset[contains(@class, 'Auth_fieldset')])[1]//input[contains(@class, 'input__textfield') and @name='name']");
    // Кнопка "Восстановить"
    private By recoverButton = By.xpath(".//button[contains(@class, 'button_button_type_primary') and text()='Восстановить']");
    // Кнопка "Войти"
    private By loginLink = By.xpath(".//a[contains(@class, 'Auth_link') and text()='Войти']");

    // Конструктор класса
    public ForgotPasswordPage(WebDriver driver){
        this.driver = driver;
    }

    @Step("Ввод email")
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Клик по кнопке Восстановить")
    public void clickRecoverButton() {
        driver.findElement(recoverButton).click();
    }

    @Step("Клик по ссылке Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

}