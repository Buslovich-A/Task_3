package yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    // Кнопка "Личный кабинет"
    private By profileButton = By.xpath(".//p[contains(@class, 'AppHeader_header__linkText') and text()='Личный Кабинет']");
    // Кнопка «Войти в аккаунт»
    private By loginToAccountButton = By.xpath("//button[contains(@class, 'button_button') and text()='Войти в аккаунт']");
    // Кнопка "Конструктор"
    private By constructorButton = By.xpath(".//p[contains(@class, 'AppHeader_header__linkText') and text()='Конструктор']");
    // Раздел "Булки"
    private By bunsSection = By.xpath(".//span[contains(@class, 'text_type_main-default') and text()='Булки']");
    // Раздел "Соусы"
    private By saucesSection = By.xpath(".//span[contains(@class, 'text_type_main-default') and text()='Соусы']");
    // Раздел "Начинки"
    private By fillingsSection = By.xpath(".//span[contains(@class, 'text_type_main-default') and text()='Начинки']");
    // Кнопка "Оформить заказ"
    private By createOrderButton = By.xpath(".//button[contains(@class, 'button_button') and text()='Оформить заказ']");

    // Конструктор класса
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Личный Кабинет")
    public void clickProfileButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(profileButton)).click();
    }

    @Step("Клик по кнопке Войти в аккаунт")
    public void clickLoginToAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(loginToAccountButton)).click();
    }

    @Step("Клик по кнопке Конструктор")
    public void clickConstructorButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Выбрать раздел Булочки")
    public void clickBunsSection() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(bunsSection)).click();
    }

    @Step("Выбрать раздел Соусы")
    public void clickSaucesSection() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(saucesSection)).click();
    }

    @Step("Выбрать раздел Начинки")
    public void clickFillingsSection() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(fillingsSection)).click();
    }

    @Step("Проверка отображения разделов Конструктора")
    public String getConstructorSectionNameText(String sectionName) {
        By selectedSection = By.xpath(".//div[contains(@class,'current')]//span[contains(@class,'text_type_main-default') and text()='" + sectionName + "']");
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(selectedSection)).getText();
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public String getCreateOrderButtonText() {
        return new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(createOrderButton)).getText();
    }

}