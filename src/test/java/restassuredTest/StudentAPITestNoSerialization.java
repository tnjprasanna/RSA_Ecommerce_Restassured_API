package restassuredTest;

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class StudentAPITestNoSerialization {

    public HashMap map = new HashMap();

   // @Test
    public void createNewStud(){
        map.put("id",101);
        map.put("firstName","Prasanna");
        map.put("lastName","Venkatesan");
        map.put("email","pv@gmail.com");
        map.put("program","Manager");

        ArrayList<String> courseList = new ArrayList<String>();
        courseList.add("Java");
        courseList.add("selenium");
        map.put("Courses",courseList);

        given()
                .contentType("application/json")
                .body(map)
                .when()
                .post("http://localhost:3000/students")
                .then()
                .statusCode(201);
    }

    @Test
    public void getStudent(){

        given()
                .when()
                .get("http://localhost:3000/students/100")
                .then()
                .statusCode(200)
                .assertThat()
                .body("id", equalTo("100"));
    }
}
