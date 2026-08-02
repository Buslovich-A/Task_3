package yandex.praktikum;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import yandex.praktikum.pageobject.ForgotPasswordPage;
import yandex.praktikum.pageobject.LoginPage;
import yandex.praktikum.pageobject.MainPage;
import yandex.praktikum.pageobject.RegisterPage;

import java.time.Duration;
import java.util.Random;

import static org.junit.Assert.assertEquals;

public class LoginTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
    UserOperations userOperations = new UserOperations();
    private String token;
    private String email;
    private String password;

    @Before
    public void setUp() {
        driver = new WebDriverCreator().createWebDriver();
        driver.get(WebDriverCreator.BASE_URL);
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        email = "bus" + new Random().nextInt(1000) + "@yandex.by";
        password = "qwer123";
        User user = new User(email, password, "Andrei");
        Response createResponse = userOperations.sendCreateUserRequest(user);
        token = createResponse.then().extract().path("accessToken");
    }

    @Test
    public void loginViaLoginToAccountButton() {
        mainPage.clickLoginToAccountButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        assertEquals("Оформить заказ", mainPage.getCreateOrderButtonText());
    }

    @Test
    public void loginViaProfileButton() {
        mainPage.clickProfileButton();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        assertEquals("Оформить заказ", mainPage.getCreateOrderButtonText());
    }

    @Test
    public void loginViaRegisterPage() {
        registerPage = new RegisterPage(driver);
        mainPage.clickProfileButton();
        loginPage.clickRegisterLink();
        registerPage.clickLoginLink();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        assertEquals("Оформить заказ", mainPage.getCreateOrderButtonText());
    }

    @Test
    public void loginViaForgotPasswordPage() {
        forgotPasswordPage = new ForgotPasswordPage(driver);
        mainPage.clickProfileButton();
        loginPage.clickPasswordRecoveryButton();
        forgotPasswordPage.clickLoginLink();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        assertEquals("Оформить заказ", mainPage.getCreateOrderButtonText());
    }

    @After
    public void tearDown() {
        if (token != null) {
            userOperations.sendDeleteUserRequest(token);
        }
        driver.quit();
    }

}