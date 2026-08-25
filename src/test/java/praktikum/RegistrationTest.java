package praktikum;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.MainPage;
import praktikum.pageobject.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {

    @Test
    public void successfulRegistration() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, password);

        Response response = userApi.loginUser(email, password);
        accessToken = response.path("accessToken");

        assertTrue(loginPage.isLoginButtonDisplayed());
    }

    @Test
    public void registrationWithShortPasswordShowsError() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, "12345");

        assertTrue(registerPage.isPasswordErrorDisplayed());
    }
}