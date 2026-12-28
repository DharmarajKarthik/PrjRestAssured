import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HTTPMethodsTest {

    int userId;
    // Get Method
        @Test(priority = 1, description = "Get Users")
        public void getUsers(){
            System.out.println(" ---- Get Users ----");
            given().when().get("https://reqres.in/api/users?page=2")
            .then().statusCode(200)
            .body("page", equalTo(2))
            .body(containsString("email"))
            .log().all()
            .log().headers();

        }

        // Post Method
        @Test(priority = 2, description = "Create User")
        public void CreateUser(){
            System.out.println(" ---- Create Users ----");
            //  HashMap<String, String> Udata = new HashMap<String, String>();
            // Udata.put("name", "morpheus");
            // Udata.put("job", "leader"); 

            userId = given()
            .contentType("application/json")
            .body("{\"name\": \"Hema\", \"job\": \"QA Lead\"}")
            .when()
            .post("https://reqres.in/api/users")
            .then()
            .statusCode(201)
            .body("name", equalTo("Hema"))
            .body("job", equalTo("QA Lead"))
            .log().all()
            .extract().jsonPath().getInt("id");
        }
        
        // Put Method
        @Test(priority = 3, dependsOnMethods ={"CreateUser"} , description = "Update User")
        public void UpdateUser(){
            System.out.println(" ---- Update Users ----");
            given()
            .contentType("application/json")
            .body("{\"name\": \"Hema\", \"job\": \"Support Engineer\"}")
            .when()
            .put("https://reqres.in/api/users/"+userId)
            .then()
            .statusCode(200)
            .body("name", equalTo("Hema"))
            .body("job", equalTo("Support Engineer"))
            .log().all();
        }

        // Delete Method
    
        @Test(priority = 4, dependsOnMethods ={"CreateUser", "UpdateUser"} , description = "Delete User")
        public void DeleteUser(){
            System.out.println(" ---- Delete Users ----");
             given()
            .contentType("application/json")
            .body("{\"name\": \"Hema\", \"job\": \"Support Engineer\"}")
            .when()
            .delete("https://reqres.in/api/users/"+userId)
            .then()
            .statusCode(204)
            .body(emptyOrNullString())
            .log().all();
        }

        //@Test
	void pathParams()
	{
		given()
			.pathParam("country","India")   // path parameter
		.when()
				.get("https://restcountries.com/v2/name/{country}")   //URL: https://restcountries.com/v2/name/India
		.then()
			.statusCode(200)
			.log().body();
	}
	
	
	@Test
	void queryParams()
	{	
		given()
			.queryParam("page", 2)
			.queryParam("id",5)
		
		.when()
				.get("https://reqres.in/api/users")  //URL: https://reqres.in/api/users?page=2&id=5
		.then()
			.statusCode(200)
			.log().body();
		
	}
	
	
        public static void main(String[] args) {
            HTTPMethodsTest httpMethods = new HTTPMethodsTest();
            httpMethods.getUsers();
            httpMethods.CreateUser();
            httpMethods.UpdateUser();
            httpMethods.DeleteUser();

        // Parameterized Get Request
            httpMethods.pathParams();
            httpMethods.queryParams();
        }
    
    

}
