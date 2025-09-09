package EndPoints;

import Base.BaseTest;
import Models.LoginUserRequest;
import Models.RegisterUserRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndpoints {

    public static Response register(RegisterUserRequest user) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .body(user)
                .when()
                .post("/api/v1/users/register");
    }

    public static Response login(LoginUserRequest user) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .body(user)
                .when()
                .post("/api/v1/users/login");
    }
}
