package yandex.praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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

    // Методы для элементов страницы
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    public void clickStellarBurgersLogo() {
        driver.findElement(stellarBurgersLogo).click();
    }

    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }

}