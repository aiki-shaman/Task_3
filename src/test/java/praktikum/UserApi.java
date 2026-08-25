package praktikum;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    private static final String BASE_URL =
            "https://qa-stellarburgers.education-services.ru";

    @Step("Create test user")
    public Response createUser(String email, String password, String name) {
        String body = "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\","
                + "\"name\":\"" + name + "\""
                + "}";

        return given()
                .header("Content-type", "application/json")
                .body(body)
                .when()
                .post(BASE_URL + "/api/auth/register");
    }

    @Step("Login test user")
    public Response loginUser(String email, String password) {
        String body = "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\""
                + "}";

        return given()
                .header("Content-type", "application/json")
                .body(body)
                .when()
                .post(BASE_URL + "/api/auth/login");
    }

    @Step("Delete test user")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(BASE_URL + "/api/auth/user");
    }
}