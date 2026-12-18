package tests;

import controllers.UserController;
import io.qameta.allure.Issue;
import io.restassured.response.Response;
import models.UserResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static testdata.TestData.*;


public class UserTests {
    private final UserController userController = new UserController();

    @Test
    @DisplayName("Успешное создание пользователя с валидными данными")
    public void createUserTest(){

        Response response = userController.createUser(DEFAULT_USER);
        UserResponse createdUserResponse = response.as(UserResponse.class);

        Assertions.assertEquals(200, response.statusCode());
        response.prettyPrint();
        Assertions.assertEquals("String", createdUserResponse.getUserName());


    }

    @Test
    @DisplayName("Баг. Отсутствие валидации пустых null-значений при создании пользователя")
    @Issue("BUG-01")
    public void createNullUserTest(){

        Response response = userController.createUser(NULL_USER);
        UserResponse createdUserResponse = response.as(UserResponse.class);

        Assertions.assertEquals(200, response.statusCode());
        response.prettyPrint();
        Assertions.assertNull(createdUserResponse.getUserName());


    }

    @Test
    @DisplayName("Ошибка 400 при передаче невалидного типа данных в поле id")
    public void createInvalidUserTest() {
        Response response = userController.createUser(INVALID_ID_TYPE_JSON);
        response.prettyPrint();

        Assertions.assertEquals(400, response.statusCode());
    }



}
