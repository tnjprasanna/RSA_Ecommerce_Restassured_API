package restassuredTest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SpecBuilderTest {

    @Test
    public void createNewStudSerialization(){
/*
        ArrayList<String> courseList= new ArrayList<String>();
        courseList.add("Java");
        courseList.add("Selenium");
*/
        Student stud = new Student();
        stud.setId(1001);
        stud.setFirstName("Mahesh");
        stud.setLastName("Kumar");
        stud.setEmail("mk@gmail.com");
        stud.setProgram("computer science");
        //stud.setCourses(courseList);

        RequestSpecification reqSpec =
                new RequestSpecBuilder().setBaseUri("http://localhost:3000").setContentType(ContentType.JSON).build();

        RequestSpecification specPost = given().spec(reqSpec).contentType(ContentType.JSON).body(stud);

        ResponseSpecification respSpec =
                new ResponseSpecBuilder().expectStatusCode(201).expectContentType(ContentType.JSON).build();

        Response response =  specPost.when()
                .post("/students")
                .then().spec(respSpec).extract().response();

        System.out.println(response.asString());
    }

    //@Test
    public void getStudDataDeSerialization(){

        Student stud = given()
                .when()
                .get("http://localhost:3000/students/100")
                .as(Student.class);

        Assert.assertEquals(stud.getId(),100);
        Assert.assertEquals(stud.getFirstName(),"Ram");
        Assert.assertEquals(stud.getLastName(),"Kumar");
        Assert.assertEquals(stud.getEmail(),"rk@gmail.com");
        Assert.assertEquals(stud.getProgram(),"Manager");
        //Assert.assertEquals(stud.getCourses().get(0), "Java");
    }
}
