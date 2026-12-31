package ChainingAPIs;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.given;
import net.minidev.json.JSONObject;
public class CreateUser {
    static final String Base_url = "https://gorest.co.in/public/v3/users";
    static final String BEARER_TOKEN = "gorest_Ui5mGUHxvOK9sxzWqriIProTPQ0eCz2u9qZEOppw2sg4VUJ9y";
    String userId;

    Faker faker = new Faker();

    @Test(priority=1)
    void createUser(ITestContext context){
        System.out.println("#=----Create User ----=#");
        JSONObject reqData = new JSONObject();
        reqData.put("name", faker.name().fullName()); 
        reqData.put("email", faker.internet().safeEmailAddress());
        reqData.put("status", "active");
        
        userId = given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
            .contentType("application/json")
            .body(reqData.toString())
        .when()
            .post(Base_url)
        .then()
            .statusCode(201)
            .extract().response().jsonPath().getString("id");
            System.out.println("Id created: "+userId);

            context.setAttribute("userId", userId);
    }
}
