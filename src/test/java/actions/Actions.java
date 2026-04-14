package actions;

import io.qameta.allure.Step;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import requests.RequestApi;
import user.User;

public class Actions {
    @Step("Получение токена пользователя")
    public static String getAccessToken(User user) {
        Response response = RequestApi.userLogin(user);
        JsonPath jsonPath = response.jsonPath();
        return jsonPath.getString("accessToken");
    }

    @Step("Удаление пользователя")
    public static void deleteUser(User user) {
        String accessToken = getAccessToken(user);

        if (accessToken != null) {
            RequestApi.deleteUser(accessToken);
        }
    }

    @Step("Регистрация пользователя через API")
    public static void userRegistration(User user) {
        RequestApi.userRegistration(user);
    }
}