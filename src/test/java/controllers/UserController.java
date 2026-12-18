package controllers;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.User;

import static constants.CommonConstants.BASE_URI;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class UserController {
    RequestSpecification requestSpecification;
    private static final String USER_ENDPOINT = "Users";

    public UserController() {
        this.requestSpecification = given()
                .accept(JSON)
                .contentType(JSON)
                .baseUri(BASE_URI);
    }

    public Response createUser(User user) {
        return given(this.requestSpecification)
                    .body(user)
                .when()
                    .post(USER_ENDPOINT)
                    .then()
                    .extract()
                    .response();
    }

    public Response createUser(String invalidUser) {
        return given(this.requestSpecification)
                .body(invalidUser)
                .when()
                .post(USER_ENDPOINT)
                .then()
                .extract()
                .response();
    }



    public Response updateUser(User user) {
        return given(this.requestSpecification)
                    .body(user)
                .when()
                    .post(USER_ENDPOINT + "/" + user.getId())
                    .then()
                    .extract()
                    .response();
    }
}
