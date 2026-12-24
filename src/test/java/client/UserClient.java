package client;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import model.User;
import model.UserCredentials;

import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.hamcrest.Matchers.equalTo;

public final class UserClient {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    private UserClient() {
    }

    private static RequestSpecification spec() {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .filter(new AllureRestAssured());
    }


    private static Response login(User user) {
        return spec()
                .body(UserCredentials.builder()
                        .email(user.getEmail())
                        .password(user.getPassword())
                        .build())
                .post("/api/auth/login");
    }

    @Step("Создать пользователя через API")
    public static void register(User user) {
        spec()
                .body(user)
                .post("/api/auth/register")
                .then().log().ifValidationFails()
                .statusCode(SC_OK)
                .body("success", equalTo(true));
    }

    @Step("Удалить пользователя, если он существует, и проверить удаление")
    public static void deleteIfExists(User user) {
        Response loginResponse = login(user);
        if (loginResponse.statusCode() != SC_OK) {
            return;
        }
        String token = loginResponse.path("accessToken");

        spec().header("Authorization", token)
                .delete("/api/auth/user")
                .then().log().ifValidationFails()
                .statusCode(SC_ACCEPTED)
                .body("success", equalTo(true));

        checkUserDeleted(user);
    }

    @Step("Проверить, что пользователь удалился: повторный вход невозможен (HTTP 401)")
    private static void checkUserDeleted(User user) {
        login(user).then().log().ifValidationFails()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}