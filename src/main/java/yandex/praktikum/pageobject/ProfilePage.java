package yandex.praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private WebDriver driver;

    // Кнопка "Конструктор"
    private By constructorButton = By.xpath(".//p[contains(@class, 'AppHeader_header__linkText') and text()='Конструктор']");
    // Логотип Stellar Burgers
    private By stellarBurgersLogo = By.xpath(".//div[contains(@class, 'AppHeader_header__logo')]//a[@href='/']");
    // Кнопка "Выход"
    private By logoutButton = By.xpath(".//button[@type='button' and text()='Выход']");

    //Конструктор
    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickStellarBurgersLogo() {
        driver.findElement(stellarBurgersLogo).click();
    }

    @Step("Клик по кнопке Выход")
    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }

    @Step("Проверка отображения кнопки Выход")
    public void checkLogoutButtonVisibility() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
    }

}