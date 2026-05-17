package CoursesBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static Commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;

public class CoursesBuilder {

    /**
     * Get a list of courses. If token is provided it will be sent in Authorization header.
     */
    public static Response getCourses(String token) {
        String apiPath = "/APIDEV/courses";

        var req = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON);

        if (token != null && !token.isEmpty()) {
            req.header("Authorization", "Bearer " + token);
        }

        return req.when()
                .get()
                .then()
                .extract()
                .response();
    }

    /**
     * Get a single course by id (UUID or numeric depending on API).
     */
    public static Response getCourseById(String courseId, String token) {
        String id = courseId == null ? "" : courseId;
        String apiPath = "/APIDEV/courses/" + id;

        var req = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON);

        if (token != null && !token.isEmpty()) {
            req.header("Authorization", "Bearer " + token);
        }

        return req.when()
                .get()
                .then()
                .extract()
                .response();
    }
}

