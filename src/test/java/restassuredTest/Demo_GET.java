package restassuredTest;

import io.restassured.response.Response;
import  org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Demo_GET {

    //@Test
    public void getData(){

        given()
                .header("Content-Type","application/json")
                .when()
                .get("http://localhost:3000/courses")
                .then()
                .statusCode(200)
                .assertThat()
                .body("Webautomation.courseTitle", contains("Selenium", "Cypress", "Playwright","gchkz"));

        /*
        // Step 1: Extract the response
Response response =
    given()
        .header("Content-Type","application/json")
    .when()
        .get("http://localhost:3000/courses")
    .then()
        .statusCode(200)
        .extract()
        .response();

// Step 2: Work with the response body
List<String> courseTitles = response.path("Webautomation.courseTitle");

// Step 3: Assert separately
assertThat(courseTitles, contains("Selenium", "Cypress", "Playwright", "gchkz"));

         */
    }
@Test
    void getData2(){
    List<String> titles = given()
                    .when()
                    .get("http://localhost:3000/courses")

                    .then()
                    .extract()
    .path("collectMany { key, value -> value.findAll { it.price.toInteger() <= 150 }.collect { it.courseTitle } }");

    System.out.println(titles);
    }
    /*
    //Without lambda
    import io.restassured.path.json.JsonPath;

import java.util.List;

String response =

given()
.when()
    .get("http://localhost:3000/courses")

.then()
    .extract()
    .asString();

JsonPath js = new JsonPath(response);

// Extract lists
List<Object> web = js.getList("Webautomation");
List<Object> api = js.getList("Api");
List<Object> mobile = js.getList("Mobile");

// Print Webautomation courses <=150
for(int i=0; i<js.getList("Webautomation").size(); i++){

    int price = Integer.parseInt(
            js.getString("Webautomation[" + i + "].price"));

    if(price <= 150){

        System.out.println(
                js.getString(
                        "Webautomation[" + i + "].courseTitle"));
    }
}

// Print Api courses <=150
for(int i=0; i<js.getList("Api").size(); i++){

    int price = Integer.parseInt(
            js.getString("Api[" + i + "].price"));

    if(price <= 150){

        System.out.println(
                js.getString(
                        "Api[" + i + "].courseTitle"));
    }
}

// Print Mobile courses <=150
for(int i=0; i<js.getList("Mobile").size(); i++){

    int price = Integer.parseInt(
            js.getString("Mobile[" + i + "].price"));

    if(price <= 150){

        System.out.println(
                js.getString(
                        "Mobile[" + i + "].courseTitle"));
    }
}
     */
}
