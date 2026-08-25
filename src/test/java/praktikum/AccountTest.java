package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import praktikum.pageobject.AccountPage;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountTest extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;

    @BeforeEach
    public void loginUser() {
        createUser();

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.login(email, password);
    }

    @Test
    public void openPersonalAccount() {
        mainPage.clickPersonalAccount();

        AccountPage accountPage = new AccountPage(driver);

        assertTrue(accountPage.isLogoutButtonDisplayed());
    }

    @Test
    public void goFromAccountToConstructor() {
        mainPage.clickPersonalAccount();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickConstructor();

        assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    public void goFromAccountToConstructorByLogo() {
        mainPage.clickPersonalAccount();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogo();

        assertTrue(mainPage.isOrderButtonDisplayed());
    }

    @Test
    public void logoutFromAccount() {
        mainPage.clickPersonalAccount();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogoutButton();

        assertTrue(loginPage.isLoginButtonDisplayed());
    }
}