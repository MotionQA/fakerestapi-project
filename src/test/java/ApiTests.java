
import controllers.UserController;
import io.restassured.response.Response;
import models.AddUserResponse;
import models.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class ApiTests {
    private final UserController userController = new UserController();

    @Test
    public void createUserTest(){
        User user = new User(0,"String","String");

        Response response = userController.createUser(user);
        AddUserResponse createdUserResponse = response.as(AddUserResponse.class);

        Assertions.assertEquals(200, response.statusCode());
        response.prettyPrint();
        Assertions.assertEquals("String", createdUserResponse.getUserName());



    }
}
