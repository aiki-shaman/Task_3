package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private By personalAccountButton = By.xpath("//*[text()='Личный Кабинет']");
    private By constructorButton = By.xpath("//*[text()='Конструктор']");
    private By stellarBurgersLogo = By.xpath("//a[@href='/']");

    private By bunsTab = By.xpath("//*[text()='Булки']");
    private By saucesTab = By.xpath("//*[text()='Соусы']");
    private By fillingsTab = By.xpath("//*[text()='Начинки']");

    private By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open main page")
    public void open() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
    }

    @Step("Click login button")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Click personal account")
    public void clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Click constructor")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Click Stellar Burgers logo")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(stellarBurgersLogo)).click();
    }

    @Step("Click buns tab")
    public void clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
    }

    @Step("Click sauces tab")
    public void clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
    }

    @Step("Click fillings tab")
    public void clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
    }

    @Step("Check order button is displayed")
    public boolean isOrderButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderButton)
        ).isDisplayed();
    }

    @Step("Check buns tab is selected")
    public boolean isBunsTabSelected() {
        return waitUntilTabSelected(bunsTab);
    }

    @Step("Check sauces tab is selected")
    public boolean isSaucesTabSelected() {
        return waitUntilTabSelected(saucesTab);
    }

    @Step("Check fillings tab is selected")
    public boolean isFillingsTabSelected() {
        return waitUntilTabSelected(fillingsTab);
    }

    private boolean waitUntilTabSelected(By locator) {
        return wait.until(driver -> {
            String className = driver.findElement(locator)
                    .findElement(By.xpath(".."))
                    .getAttribute("class");

            return className != null && className.contains("current");
        });
    }
}