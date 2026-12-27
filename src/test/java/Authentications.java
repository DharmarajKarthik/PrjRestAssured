
import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.given;

public class Authentications {
    // Basic Authentication

    //@Test
    void basicAuth(){
    given().
    auth().basic("postman", "password").
    when().get("https://postman-echo.com/basic-auth").
    then().
    statusCode(200)
    .body("authenticated", equalTo(true))
    .log().all();
    }


    // Basic Preemptive Authentication
    //@Test
    void basicPreemptiveAuth(){
    given().
    auth().preemptive().basic("postman", "password").
    when().get("https://postman-echo.com/basic-auth").
    then().
    statusCode(200)
    .body("authenticated", equalTo(true))
    .log().all();
    }
    
    // Digest Authentication
//@Test
void digestAuth(){
given().
    auth().digest("postman", "password").
    when().get("https://postman-echo.com/basic-auth").
    then().
    statusCode(200)
    .body("authenticated", equalTo(true))
    .log().all();
}
 
// bearer token authentication

// API Key Authentication
@Test
void apiKeyAuth(){
    given()
    .queryParam("city", "Kolkata")
    .queryParam("appid","" )
    .when().get("https://api.openweathermap.org/data/2.5/weather")
    .then()
    .statusCode(200)
    .log().body();
}*/




    public static void main(String[] args) {
        Authentications auth = new Authentications();
        auth.basicAuth();
        auth.basicPreemptiveAuth();
        auth.digestAuth();
        //auth.bearerTokenAuth(); 
        //auth.apiKeyAuth();
    }
}
