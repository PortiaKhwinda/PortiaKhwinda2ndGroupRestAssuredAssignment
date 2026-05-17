package TestimonialsBuilder;

import PayloadBuilder.TestimonialPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static Commons.Paths.BASE_URL;
import static PayloadBuilder.TestimonialPayload.*;
import static io.restassured.RestAssured.given;

public class TestimonialBuilder {

    private static String datalId;

    public static Response createtestimonial(String title,
                                             String content,
                                             Number rating,
                                             Boolean isPublic,
                                             String userToken) {

        String apiPath = "/APIDEV/testimonials"; // ✅ correct endpoint

        Response response = given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOiIxMmFlNTZkZi1iNGMyLTRlYTUtYmI3ZS1lMzNiMThiN2IyYjkiLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSIsInJvbGUiOiJhZG1pbiIsImlhdCI6MTc3OTAwNzY1NywiZXhwIjoxNzc5MDk0MDU3fQ.JZw9TaN7FipV1QjLB4HMCtnsSA5v1QcKR0eo4s6DCkQ")
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(TestimonialPayload.createtestimonial(
                        title, content, rating, isPublic
                ).toString())
                .when()
                .post()
                .then()
                .extract()
                .response();

        // capture created testimonial id for later update/delete
        try {
            // API returns capitalized Id field as a string (UUID)
            datalId = response.jsonPath().getString("data.Id");
        } catch (Exception ignore) {
            datalId = null;
        }

        return response;
    }
    public static Response updateTestimonial(String testimonialId,
                                             String title,
                                             String content,
                                             Number rating,
                                             Boolean isPublic,
                                             String token) {

        // prefer the explicit id passed in; fallback to previously captured id
        String idToUse = (testimonialId != null && !testimonialId.isEmpty()) ? testimonialId : datalId;
        String apiPath = "/APIDEV/testimonials/" + idToUse;

        return given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOiIxMmFlNTZkZi1iNGMyLTRlYTUtYmI3ZS1lMzNiMThiN2IyYjkiLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSIsInJvbGUiOiJhZG1pbiIsImlhdCI6MTc3OTAwNzY1NywiZXhwIjoxNzc5MDk0MDU3fQ.JZw9TaN7FipV1QjLB4HMCtnsSA5v1QcKR0eo4s6DCkQ")
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(updatetestimonial(
                        title, content, rating
                ).toString())
                .when()
                .put()   // or .patch()
                .then()
                .extract()
                .response();
    }

    // delete testimonial by id (uses passed id or previously captured id)
    public static Response deleteTestimonial(String testimonialId, String token) {
        String idToUse = (testimonialId != null && !testimonialId.isEmpty()) ? testimonialId : datalId;
        String apiPath = "/APIDEV/testimonials/" + idToUse;

        return given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOiIxMmFlNTZkZi1iNGMyLTRlYTUtYmI3ZS1lMzNiMThiN2IyYjkiLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSIsInJvbGUiOiJhZG1pbiIsImlhdCI6MTc3OTAwNzY1NywiZXhwIjoxNzc5MDk0MDU3fQ.JZw9TaN7FipV1QjLB4HMCtnsSA5v1QcKR0eo4s6DCkQ")
                .accept(ContentType.JSON)
                .when()
                .delete()
                .then()
                .extract()
                .response();
    }
}
