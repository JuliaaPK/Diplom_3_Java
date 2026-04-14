package requests;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.praktikum.stellarburgers.pages.Urls;
import user.User;

import static io.restassured.RestAssured.given;

public class RequestApi {

    @Step("Регистрация пользователя /requestAPI")
    public static void userRegistration(User user) {
        given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(Urls.USER_REGISTRATION_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Логин юзера /requestAPI")
    public static Response userLogin(User user) {
        return given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(Urls.USER_LOGIN_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Удаление пользователя /requestAPI")
    public static void deleteUser(String accessToken) {
        given()
                .header("Authorization", accessToken)
                .when()
                .delete(Urls.USER_DELETE_ENDPOINT)
                .then()
                .extract()
                .response();
    }
}