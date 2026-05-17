package TestimonialsTests;

import CoursesBuilder.CoursesBuilder;
import TestimonialsBuilder.TestimonialBuilder;
import UserLoginBuilder.UserLoginBuilder;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

import static org.hamcrest.CoreMatchers.equalTo;

public class TestimonialandGetCoursesTests {
    static String email;
    static String password;
    static Faker faker = new Faker();
    static String title;
    static String content;
    static Number rating;
    static Boolean isPublic;
    static String userToken;
    private static String datalId;
    private static String dataId;

    @BeforeClass
    public static void setUpData() {
        email = "admin@gmail.com";
        password = "@12345678";
        title = "Great Service";
       content = "Really enjoyed it!";
        rating = 5;
       isPublic = true;
    }

    @Test(priority = 1)
    public void userLoginTest() {
        UserLoginBuilder.loginUser(email, password)
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .body("success", equalTo(true));

        // capture token for use in subsequent requests
        userToken = UserLoginBuilder.getUserToken();

    }
    @Test(priority = 2)
    public void createTestimonial() {
        Response response = TestimonialBuilder.createtestimonial(
                "Great service",
                "Really enjoyed it!",
                5,
                true,
                userToken);;

        ValidatableResponse all = response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 201);

        // capture created testimonial id for later update
        try {
            dataId = response.jsonPath().getString("data.Id");
            datalId = dataId;
        } catch (Exception ignore) {
            dataId = null;
            datalId = null;
        }
    }

    @Test(priority = 3, dependsOnMethods = "createTestimonial")
    public void updateTestimonial() {
        System.out.println("Updating ID: " + dataId);
        Response response = TestimonialBuilder.updateTestimonial(

                dataId,
                "Updated Title",
                "Updated Content",
                5,
                false,
                userToken);;


        response.then().log().all()
                .statusCode(200)
                .body("data.Title", equalTo("Updated Title"))
                .body("data.Content", equalTo("Updated Content"))
                .body("data.Rating", equalTo(5))
                .body("data.IsPublic", equalTo(1));

    }

    @Test(priority = 4, dependsOnMethods = "updateTestimonial")
    public void deleteTestimonial() {
        System.out.println("Deleting ID: " + dataId);
        Response response = TestimonialBuilder.deleteTestimonial(dataId, userToken);

        response.then().log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }
    @Test (priority = 5, dependsOnMethods = "deleteTestimonial")
    public void getCoursesList() {
        Response r = CoursesBuilder.getCourses(userToken);
        r.then().log().all();
        Assert.assertTrue(r.getStatusCode() == 200 || r.getStatusCode() == 201, "unexpected status code: " + r.getStatusCode());
    }

    @Test(priority = 6, dependsOnMethods = "getCoursesList")
    public void getCourseById_example() {
        // If you know an existing course id you can replace this value. This just demonstrates usage.
        String exampleId = ""; // leave empty to call /APIDEV/courses/
        Response r = CoursesBuilder.getCourseById(exampleId, userToken);
        r.then().log().all();
        Assert.assertTrue(r.getStatusCode() == 200 || r.getStatusCode() == 404, "unexpected status code: " + r.getStatusCode());
    }
}


