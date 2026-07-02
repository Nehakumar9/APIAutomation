package api.endpoints;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.ResourceBundle;
import static io.restassured.RestAssured.*;

public class UserEndPointsFromProperties {
   static ResourceBundle getUrl(){
        ResourceBundle resourceBundle = ResourceBundle.getBundle("routes");
        return resourceBundle;
    }

    public static Response createUser(User paylaod){
        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(paylaod)
                .when()
                    .post(getUrl().getString("post_url"));
        return response;
    }

    public static Response readUser(String userName){
        Response response =
                given()
                    .accept(ContentType.JSON)
                    .pathParam("username", userName)
                .when()
                    .get(getUrl().getString("get_url"));
        return response;
    }

    public static Response updateUser(String userName, User payload){
        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .pathParam("username", userName)
                    .body(payload)
                .when()
                    .put(getUrl().getString("update_url"));
        return response;
    }

    public static Response deleteUser(String userName){
        Response response =
                given()
                    .accept(ContentType.JSON)
                    .pathParam("username", userName)
                .when()
                    .delete(getUrl().getString("delete_url"));
        return response;
    }
}
