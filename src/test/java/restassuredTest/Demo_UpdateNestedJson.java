package restassuredTest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Demo_UpdateNestedJson {

    @Test
    public void addCourseToWebAutomation() throws Exception {

        RestAssured.baseURI = "http://localhost:3000";

        // Step 1: GET existing JSON
        String response = given()
                        .when()
                        .get("/courses")
                        .then()
                        .statusCode(200)
                        .extract()
                        .asString();

        // Step 2: Convert String to JSON
        ObjectMapper mapper = new ObjectMapper();

        JsonNode root = mapper.readTree(response);

        // Step 3: Navigate to nested array
        ArrayNode webAutomationArray =
                (ArrayNode) root.get("Webautomation");

        // Step 4: Create new course
        ObjectNode newCourse = mapper.createObjectNode();

        newCourse.put("courseTitle", RestUtils.getCourseTitle());
        newCourse.put("price", RestUtils.getCoursePrice());

        // Step 5: Add into array
        webAutomationArray.add(newCourse);

        // Step 6: PUT updated JSON
        given()
                .contentType("application/json")
                .body(root.toPrettyString())

                .when()
                .put("/courses")

                .then()
                .statusCode(200);

        // Print updated JSON
        System.out.println(root.toPrettyString());
    }
}