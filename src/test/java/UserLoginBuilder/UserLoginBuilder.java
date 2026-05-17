package UserLoginBuilder;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static Commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;
import PayloadBuilder.UserPayload;



public class UserLoginBuilder {
    private static String userToken;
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

    // expose captured token to tests/builders
    public static String getUserToken() {
        return userToken;
    }

}
