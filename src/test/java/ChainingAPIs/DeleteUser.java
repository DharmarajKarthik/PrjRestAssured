package ChainingAPIs;
import static org.hamcrest.Matchers.emptyOrNullString;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUser {
    static final String Base_url = "https://gorest.co.in/public/v3/users";
    static final String BEARER_TOKEN = "gorest_Ui5mGUHxvOK9sxzWqriIProTPQ0eCz2u9qZEOppw2sg4VUJ9y";

     @Test(dependsOnMethods={"ChainingAPIs.UpdateUser.updateUser"})
    void deleteUser(ITestContext context){
        System.out.println("#=----Delete User ----=#");
        given()
            .headers("Authorization", "Bearer " + BEARER_TOKEN)
            .contentType("application/json")
            .pathParam("id", context.getAttribute("userId"))
        .when()
            .delete(Base_url+"/{id}")
        .then()
        .statusCode(204)
        .body(emptyOrNullString());
       
    }
}
