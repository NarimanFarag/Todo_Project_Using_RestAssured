package TestCases;

import Base.BaseTest;
import EndPoints.UserEndpoints;
import Models.LoginUserRequest;
import Models.RegisterUserRequest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class UserTests {
    @Test
    public void testPositiveRegister() {
        RegisterUserRequest user = new RegisterUserRequest("haidyg@example.com", "haidy","karim","Ab?cd!ef");

        Response response=UserEndpoints.register(user);
        BaseTest.token = response.path("access_token");
        System.out.println("Token stored in BaseTest: " + BaseTest.token);
        response
                .then()
                .statusCode(201);
    }

    @Test
    public void testNegativeRegister() {
        RegisterUserRequest user = new RegisterUserRequest(" ", " "," ","? ");// invalid data

        UserEndpoints.register(user)
                .then()
                .statusCode(400);
    }
    @Test
    public void testPositiveLogin() {
        LoginUserRequest user = new LoginUserRequest("haidyg@example.com", "Ab?cd!ef");

        Response response=UserEndpoints.login(user);
        BaseTest.token = response.path("access_token");
        System.out.println("Token stored in BaseTest: " + BaseTest.token);
        response
                .then()
                .statusCode(200);
    }
    @Test
    public void testNegativeLogin() {
        LoginUserRequest user = new LoginUserRequest("haid@example.com", "Ab?cd!ef");

        UserEndpoints.login(user)
                .then()
                .statusCode(400);
    }
}
