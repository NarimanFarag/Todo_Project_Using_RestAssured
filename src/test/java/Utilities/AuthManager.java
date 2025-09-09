package Utilities;
import EndPoints.UserEndpoints;

import Models.LoginUserRequest;
import io.restassured.response.Response;
public class AuthManager {

        private static String token;

        public static String getToken() {
            if (token == null) { // login only once and reuse
                LoginUserRequest user = new LoginUserRequest("haidyg@example.com", "Ab?cd!ef");
                Response response = UserEndpoints.login(user);
                token = response.path("access_token");
            }
            return token;
        }
    }


