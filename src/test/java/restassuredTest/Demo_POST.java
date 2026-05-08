package restassuredTest;

import io.restassured.RestAssured;
import org.testng.annotations.*;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class Demo_POST {

    public static HashMap map = new HashMap();

    @BeforeClass
    public void postdata(){

        map.put("courseTitle", RestUtils.getCourseTitle());
        map.put("price", RestUtils.getCoursePrice());

        RestAssured.baseURI = "http://localhost:3000";

        // Correct endpoint
        RestAssured.basePath = "/Webautomation";
    }

    @Test
    public void testPost(){

        given()
                .contentType("application/json")
                .body(map)

                .when()
                .post()

                .then()
                .statusCode(201);
    }
}