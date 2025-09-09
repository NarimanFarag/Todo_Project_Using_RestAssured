package Base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseTest {
    public static String token;
    public RequestSpecification request;

    public BaseTest() {
        RestAssured.baseURI = "https://todo.qacart.com";
        request = RestAssured.given()
                .contentType("application/json");
    }
}
