package ChainingAPIs;
import static org.hamcrest.Matchers.emptyOrNullString;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.given;
import net.minidev.json.JSONObject;

public class ChainingAPIs {
    
    static final String Base_url = "https://gorest.co.in/public/v3/users";
    static final String BEARER_TOKEN = "gorest_Ui5mGUHxvOK9sxzWqriIProTPQ0eCz2u9qZEOppw2sg4VUJ9y";
    String userId;

    Faker faker = new Faker();

    @Test(priority=1)
    void createUser(){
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
    }

    @Test(dependsOnMethods={"createUser"}) 
    void getUser(){
        System.out.println("#=----Get User ----=#");
        given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
             .contentType("application/json")
             .pathParam("id", userId)
        .when()
            .get(Base_url+"/{id}")
        .then()
            . statusCode(200)
            .log().body();
    }

    @Test(dependsOnMethods={"getUser"}) 
    void updateUser(){
        System.out.println("#=----Update User ----=#");
        JSONObject reqData = new JSONObject();
        reqData.put("name", faker.name().fullName()); 
        reqData.put("email", faker.internet().safeEmailAddress());
        reqData.put("status", "inactive");
       
       
        given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
            .contentType("application/json")
             .body(reqData.toString())
            .pathParam("id", userId)
        .when()
            .patch(Base_url+"/{id}")
        .then()
        . statusCode(200)
            .log().body();
    }

    @Test(dependsOnMethods={"updateUser"})
    void deleteUser(){
        System.out.println("#=----Delete User ----=#");
        given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
            .contentType("application/json")
            .pathParam("id", userId)
        .when()
            .delete(Base_url+"/{id}")
        .then()
        .statusCode(204)
        .body(emptyOrNullString());
       
    }
    public static void main(String[] args){
        ChainingAPIs chainedAPI = new ChainingAPIs();

        chainedAPI.createUser();
        chainedAPI.getUser();
        chainedAPI.updateUser();
        chainedAPI.deleteUser();

    }
}
