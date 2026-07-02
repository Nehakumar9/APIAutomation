package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {

        // 1. Create User (POST)
        public static Response createUser(User payload) {
            Response response =
                    given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(payload)
                    .when()
                        .post(Routes.post_url);

            return response;
        }

        // 2. Read User (GET)
        public static Response readUser(String userName) {
            Response response =
                    given()
                        .accept(ContentType.JSON)
                        .pathParam("username", userName) // Binds to {username} in your URL
                    .when()
                        .get(Routes.get_url);

            return response;
        }

        // 3. Update User (PUT)
        public static Response updateUser(String userName, User payload) {
            Response response =
                    given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .pathParam("username", userName)
                        .body(payload)
                    .when()
                        .put(Routes.update_url);

            return response;
        }

        // 4. Delete User (DELETE)
        public static Response deleteUser(String userName) {
            Response response =
                    given()
                        .accept(ContentType.JSON)
                        .pathParam("username", userName)
                    .when()
                        .delete(Routes.delete_url);

            return response;
        }
    }



