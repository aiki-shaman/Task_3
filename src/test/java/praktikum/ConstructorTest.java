package praktikum;

import org.junit.jupiter.api.Test;
import praktikum.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    public void switchToBunsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue(mainPage.isBunsTabSelected());
    }

    @Test
    public void switchToSaucesSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickSaucesTab();

        assertTrue(mainPage.isSaucesTabSelected());
    }

    @Test
    public void switchToFillingsSection() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickFillingsTab();

        assertTrue(mainPage.isFillingsTabSelected());
    }
}