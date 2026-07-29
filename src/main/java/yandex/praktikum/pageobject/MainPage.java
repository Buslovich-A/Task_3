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
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    @Step("Клик по кнопке Личный Кабинет")
    public void clickProfileButton() {
        driver.findElement(profileButton).click();
    }

    @Step("Клик по кнопке Войти в аккаунт")
    public void clickLoginToAccountButton() {
        driver.findElement(loginToAccountButton).click();
    }

    @Step("Клик по кнопке Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Выбрать раздел Булочки")
    public void clickBunsSection() {
        driver.findElement(bunsSection).click();
    }

    @Step("Выбрать раздел Соусы")
    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
    }

    @Step("Выбрать раздел Начинки")
    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
    }

    @Step("Проверка открытия раздела Конструктора")
    public void checkConstructorSectionVisibility(String sectionName) {
        By selectedSection = By.xpath(".//div[contains(@class,'current')]//span[contains(@class,'text_type_main-default') and text()='" + sectionName + "']");
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(selectedSection));
    }

    public By getLoginToAccountButton() {
        return loginToAccountButton;
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public void checkCreateOrderButtonVisibility() {
        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(createOrderButton));
    }

}