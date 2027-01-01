import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertEquals;


public class SerializationDeserialization {

    String stuId;
    @Test
    public void SerializationTest(){
        System.out.println("#=----Serialization Test----=#");
        String courses[] = {"Java", "Selenium", "RestAssured"};
        StudentPojo stu = new StudentPojo("Richard Alford", "Erie, PA", "9876543210", courses);

        stuId=given()
                    .contentType("application/json")
                    .body(stu)
                . when()
                    .post("http://localhost:3000/students")
                .then()
                    .statusCode(201)
                    .log().body()
                    .extract().response().jsonPath().getString("id");

        System.out.println("Student ID Generate: "+stuId);

    }
    @Test(dependsOnMethods = "SerializationTest" )
    public void DeSerializationTest(){
        System.out.println("#=----De-Serialization Test----=#");
        Response jsonResp = given()
                .pathParam("id", stuId)
        .when()
                .get("http://localhost:3000/students/{id}")
        .then()
                .statusCode(200)
                .log().body()
                .extract().response();

        StudentPojo stu = jsonResp.as(StudentPojo.class);
        assertEquals("Richard Alford", stu.getName());
        assertEquals("Erie, PA", stu.getLocation());
        assertEquals("9876543210", stu.getPhone());
        assertEquals("RestAssured", stu.getCourses()[2]);

        System.out.println("Student Details: "+stu);
    }

    @Test(dependsOnMethods = "DeSerializationTest")
    public void DeleteStudentTest(){
        System.out.println("#=----Delete Student Test----=#");
        given()
                .pathParam("id", stuId)
        .when()
                .delete("http://localhost:3000/students/{id}")
        .then()
                .statusCode(200)
                .log().body();

    }
}
