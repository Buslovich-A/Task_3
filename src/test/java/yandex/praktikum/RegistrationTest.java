package yandex.praktikum;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import yandex.praktikum.pageobject.LoginPage;
import yandex.praktikum.pageobject.MainPage;
import yandex.praktikum.pageobject.RegisterPage;

import java.time.Duration;
import java.util.Random;

public class RegistrationTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private String email = "bus" + new Random().nextInt(1000) + "@yandex.by";
    private String password = "qwer123";
    UserOperations userOperations = new UserOperations();
    private String token;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new Browser().getWebDriver("chrome", options);
        mainPage = new MainPage(driver);
        driver.get("https://qa-stellarburgers.education-services.ru/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        mainPage.clickLoginToAccountButton();
        loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();
        registerPage = new RegisterPage(driver);
    }

    @Test
    public void registrationWithCorrectData() {
        registerPage.enterName("Андрей");
        registerPage.enterEmail(email);
        registerPage.enterPassword(password);
        registerPage.clickRegisterButton();
        loginPage.checkLoginPageVisibility();
        UserLogin userLogin = new UserLogin(email, password);
        Response loginResponse = userOperations.sendLoginUserRequest(userLogin);
        token = loginResponse.then().extract().path("accessToken");
    }

    @Test
    public void registrationWithIncorrectData() {
        registerPage.enterName("Андрей");
        registerPage.enterEmail(email);
        registerPage.enterPassword("test1");
        registerPage.clickRegisterButton();
        registerPage.checkIncorrectPasswordMessageVisibility();
    }

    @After
    public void tearDown() {
        if (token != null) {
            userOperations.sendDeleteUserRequest(token);
        }
        driver.quit();
    }

}