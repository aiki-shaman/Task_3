package praktikum;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import praktikum.browser.BrowserFactory;

public class BaseTest {

    protected WebDriver driver;
    protected UserApi userApi;

    protected String email;
    protected String password;
    protected String name;
    protected String accessToken;

    @BeforeEach
    public void setUp() {
        BrowserFactory browserFactory = new BrowserFactory();
        driver = browserFactory.getDriver();

        userApi = new UserApi();

        email = "user" + System.currentTimeMillis() + "@mail.ru";
        password = "123456";
        name = "Max";
    }

    protected void createUser() {
        Response response = userApi.createUser(email, password, name);
        accessToken = response.path("accessToken");
    }

    @AfterEach
    public void tearDown() {
        if (accessToken != null) {
            userApi.deleteUser(accessToken);
        }

        if (driver != null) {
            driver.quit();
        }
    }
}