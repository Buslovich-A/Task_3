package yandex.praktikum.pageobject;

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

    // Конструктор класса MainPage
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    // Методы для элементов главной страницы
    public void clickProfileButton() {
        driver.findElement(profileButton).click();
    }

    public void clickLoginToAccountButton() {
        driver.findElement(loginToAccountButton).click();
    }

    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    public void clickBunsSection() {
        driver.findElement(bunsSection).click();
    }

    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
    }

    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
    }

    public void checkConstructorSectionVisibility(String sectionName) {
        By selectedSection = By.xpath(".//div[contains(@class,'current')]//span[contains(@class,'text_type_main-default') and text()='" + sectionName + "']");
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(selectedSection));
    }

}