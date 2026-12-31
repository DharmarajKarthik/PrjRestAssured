package ChainingAPIs;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.given;
import net.minidev.json.JSONObject;

public class UpdateUser {
    static final String Base_url = "https://gorest.co.in/public/v3/users";
    static final String BEARER_TOKEN = "gorest_Ui5mGUHxvOK9sxzWqriIProTPQ0eCz2u9qZEOppw2sg4VUJ9y";

     Faker faker = new Faker();
     @Test(dependsOnMethods={"ChainingAPIs.Getuser.getUser"}) 
    void updateUser(ITestContext context){
        System.out.println("#=----Update User ----=#");
        JSONObject reqData = new JSONObject();
        reqData.put("name", faker.name().fullName()); 
        reqData.put("email", faker.internet().safeEmailAddress());
        reqData.put("status", "inactive");
       
       
        given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
            .contentType("application/json")
             .body(reqData.toString())
            .pathParam("id", context.getAttribute("userId"))
        .when()
            .patch(Base_url+"/{id}")
        .then()
        . statusCode(200)
            .log().body();
    }

}
