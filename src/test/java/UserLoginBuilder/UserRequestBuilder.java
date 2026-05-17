package UserLoginBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import PayloadBuilder.UserPayload;

import static Commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class UserRequestBuilder {


    static String userToken;


    public static Response loginUser(String email, String password) {

        String apiPath = "/APIDEV/login";
        Response response = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(UserPayload.userLoginPayload(email, password))
                .post()
                .then()
                .extract().response();
        userToken = response.jsonPath().getString("data.token");
        return response;

    }

}
