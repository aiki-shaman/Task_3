package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import praktikum.pageobject.ForgotPasswordPage;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.MainPage;
import praktikum.pageobject.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @BeforeEach
    public void createTestUser() {
        createUser();
    }

    @Test
    public void loginFromMainPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    public void loginFromPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickPersonalAccount();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    public void loginFromRegistrationPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        loginPage.login(email, password);

        assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    public void loginFromForgotPasswordPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPasswordLink();

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        loginPage.login(email, password);

        assertTrue(mainPage.isOrderButtonDisplayed());
    }
}