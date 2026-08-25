package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By logoutButton = By.xpath("//button[text()='Выход']");
    private By constructorButton = By.xpath("//*[text()='Конструктор']");
    private By stellarBurgersLogo = By.xpath("//a[@href='/']");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Click logout button")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Click constructor")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Click Stellar Burgers logo")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(stellarBurgersLogo)).click();
    }

    @Step("Check logout button is displayed")
    public boolean isLogoutButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(logoutButton)
        ).isDisplayed();
    }
}