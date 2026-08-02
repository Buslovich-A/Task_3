package yandex.praktikum;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import yandex.praktikum.pageobject.MainPage;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new WebDriverCreator().createWebDriver();
        driver.get(WebDriverCreator.BASE_URL);
        mainPage = new MainPage(driver);
    }

    @Test
    public void selectBunsSection() {
        mainPage.clickSaucesSection();
        mainPage.clickBunsSection();
        assertEquals("Булки", mainPage.getConstructorSectionNameText("Булки"));
    }

    @Test
    public void selectSaucesSection() {
        mainPage.clickSaucesSection();
        assertEquals("Соусы", mainPage.getConstructorSectionNameText("Соусы"));
    }

    @Test
    public void selectFillingsSection() {
        mainPage.clickFillingsSection();
        assertEquals("Начинки", mainPage.getConstructorSectionNameText("Начинки"));
    }

    @After
    public void teardown() {
        driver.quit();
    }

}