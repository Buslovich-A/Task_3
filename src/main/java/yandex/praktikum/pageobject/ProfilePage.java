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
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickStellarBurgersLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(stellarBurgersLogo)).click();
    }

    @Step("Клик по кнопке Выход")
    public void clickLogoutButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Проверка отображения кнопки Выход")
    public String getLogoutButtonText() {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).getText();
    }

}