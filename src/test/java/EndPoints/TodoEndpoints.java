package EndPoints;

import Base.BaseTest;
import Models.Todo;
import Utilities.AuthManager;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TodoEndpoints {

    public static Response addTodo(Todo todo) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .header("Authorization", "Bearer " + AuthManager.getToken())
                .body(todo)
                .when()
                .post("/api/v1/tasks");
    }

    public static Response getTodo(Todo request) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .header("Authorization", "Bearer " + AuthManager.getToken())
                .body(request)
                .when()
                .get("/api/v1/tasks");
    }


    public static Response updateTodo(Todo request,String id) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .header("Authorization", "Bearer " + AuthManager.getToken())
                .body(request)
                .pathParam("task_id", id)
                .when()
                .put("/api/v1/tasks/{task_id}");

    }
    public static Response deleteTodo(String id) {
        return given()
                .contentType("application/json")
                .spec(new BaseTest().request)
                .header("Authorization", "Bearer " + AuthManager.getToken())
                .pathParam("task_id", id)
                .when()
                .delete("/api/v1/tasks/{task_id}");
    }

}
