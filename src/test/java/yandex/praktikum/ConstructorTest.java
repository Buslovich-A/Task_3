package yandex.praktikum;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import yandex.praktikum.pageobject.MainPage;

import java.time.Duration;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new Browser().getWebDriver("chrome", options);
        mainPage = new MainPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://qa-stellarburgers.education-services.ru/");
    }

    @Test
    public void selectBunsSection() {
        mainPage.clickSaucesSection();
        mainPage.clickBunsSection();
        mainPage.checkConstructorSectionVisibility("Булки");
    }

    @Test
    public void selectSaucesSection() {
        mainPage.clickSaucesSection();
        mainPage.checkConstructorSectionVisibility("Соусы");
    }

    @Test
    public void selectFillingsSection() {
        mainPage.clickFillingsSection();
        mainPage.checkConstructorSectionVisibility("Начинки");
    }

    @After
    public void teardown() {
        driver.quit();
    }

}
