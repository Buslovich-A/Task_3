package yandex.praktikum;


import io.restassured.response.Response;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserOperations {

    String baseUrl = "https://qa-stellarburgers.education-services.ru/api";

    @Step("Create user (POST /auth/register)")
    public Response sendCreateUserRequest(User user){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .post(baseUrl + "/auth/register");
    }

    @Step("Login user (POST /auth/login)")
    public Response sendLoginUserRequest(UserLogin userLogin){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(userLogin)
                .when()
                .post(baseUrl + "/auth/login");
    }

    @Step("Update user with authorization (PATCH /auth/user)")
    public Response sendUpdateUserRequest(User user, String token){
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .and()
                .body(user)
                .when()
                .patch(baseUrl + "/auth/user");
    }

    @Step("Update user without authorization (PATCH /auth/user)")
    public Response sendUpdateUserRequest(User user){
        return given()
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .patch(baseUrl + "/auth/user");
    }

    @Step("Check status code")
    public void checkStatusCode(Response response, int statusCode){
        response.then().assertThat().statusCode(statusCode);
    }

    @Step("Check success response body")
    public void checkSuccessResponse(Response response, boolean result){
        response.then().assertThat().body("success",equalTo(result));
    }

    @Step("Check error response")
    public void checkErrorResponseMessage(Response response, String message){
        response.then().assertThat().body("message",equalTo(message));
    }

    @Step("Delete user (DELETE /auth/user)")
    public Response sendDeleteUserRequest(String token){
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .when()
                .delete(baseUrl + "/auth/user");
    }

}