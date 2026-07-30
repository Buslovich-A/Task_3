package yandex.praktikum;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import yandex.praktikum.pageobject.*;

import java.time.Duration;
import java.util.Random;

public class ProfileTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;
    UserOperations userOperations = new UserOperations();
    private String token;
    private String email;
    private String password;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new Browser().getWebDriver("chrome", options);
        mainPage = new MainPage(driver);
        driver.get("https://qa-stellarburgers.education-services.ru/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        loginPage = new LoginPage(driver);
        email = "bus" + new Random().nextInt(1000) + "@yandex.by";
        password = "qwer123";
        User user = new User(email, password, "Andrei");
        Response createResponse = userOperations.sendCreateUserRequest(user);
        token = createResponse.then().extract().path("accessToken");
        profilePage = new ProfilePage(driver);
        mainPage.clickLoginToAccountButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    @Test
    public void redirectToProfileByClickToProfileButton() {
        mainPage.clickProfileButton();
        profilePage.checkLogoutButtonVisibility();
    }

    @Test
    public void redirectToConstructor() {
        mainPage.clickProfileButton();
        profilePage.clickConstructorButton();
        mainPage.checkCreateOrderButtonVisibility();
    }

    @Test
    public void redirectToMainPageByClickStellarBurgersLogo() {
        mainPage.clickProfileButton();
        profilePage.clickStellarBurgersLogo();
        mainPage.checkCreateOrderButtonVisibility();
    }

    @Test
    public void checkLogout() {
        mainPage.clickProfileButton();
        profilePage.clickLogoutButton();
        loginPage.checkLoginPageVisibility();
    }


    @After
    public void tearDown() {
        if (token != null) {
            userOperations.sendDeleteUserRequest(token);
        }
        driver.quit();
    }

}