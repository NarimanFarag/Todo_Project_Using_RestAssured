package TestCases;

import Base.BaseTest;
import EndPoints.TodoEndpoints;
import Models.Todo;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class TodoTests extends BaseTest {
    @Test
    public void testGetAllTasks() {
        Todo newTodo = new Todo();
        Response response = TodoEndpoints.getTodo(newTodo);
        response
                .then()
                .statusCode(200);

    }
    @Test
    public void testAddTask() {
        Todo newTodo = new Todo(false, "TestTask1");
        Response response = TodoEndpoints.addTodo(newTodo);

        response
                .then()
                .log().all()
                .statusCode(201);

    }

    @Test
    public void testDeleteTask() {
        Response response = TodoEndpoints.deleteTodo("68baffd166baca0015a42aef");
        response
                .then()
                .log().all()
                .statusCode(200);

    }
    @Test
    public void testDeleteTaskWithInvalidId() {
        Response response = TodoEndpoints.deleteTodo("6baffd166baca0015a42aef");
        response
                .then()
                .log().all()
                .statusCode(500);

    }
    @Test
    public void testUpdateTask() {
        Todo newTodo = new Todo(true, "nmnmsdnsmndf");
        Response response = TodoEndpoints.updateTodo(newTodo,"68bb034b66baca0015a42af8");

        response
                .then()
                .log().all()
                .statusCode(200)
                .body("isCompleted", equalTo(true));

    }
}
