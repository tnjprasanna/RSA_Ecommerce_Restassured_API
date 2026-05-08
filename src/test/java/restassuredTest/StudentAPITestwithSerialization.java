package restassuredTest;

import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class StudentAPITestwithSerialization {

    //@Test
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

        given()
                .contentType(ContentType.JSON)
                .body(stud)
                .when()
                .post("http://localhost:3000/students")
                .then().statusCode(201);
    }

    @Test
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
