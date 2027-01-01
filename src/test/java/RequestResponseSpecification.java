import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RequestResponseSpecification {
    RequestSpecification httpReq;
    ResponseSpecification httpResp;
    @BeforeMethod
    public void setUp(){
        RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
        reqBuilder.setBaseUri("http://localhost:3000");
        reqBuilder.setBasePath("/students");
        reqBuilder.addHeader("Content-Type", "application/json");

        httpReq = reqBuilder.build();

        ResponseSpecBuilder respBuilder = new ResponseSpecBuilder();
        respBuilder.expectStatusCode(200);
        httpResp = respBuilder.build();
    }

    @Test
    public void getAllStudents(){
        RestAssured.given()
                .spec(httpReq)
                .when()
                .get()
                .then()
                .spec(httpResp)
                .log().body();
    }

}
