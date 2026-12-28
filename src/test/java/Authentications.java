
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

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

/*void GHbearerTokenAuth(){
    given()
    .auth().oauth2("ghp_XXXXXXXXXXXXXXXXXXXXXXXXXXXXXX")
    .when().get("github repo link").
    then()
    .statusCode(200);
}

// API Key Authentication
@Test
void apiKeyAuth(){
    given()
    .queryParam("city", "Kolkata")
    .queryParam("appid","TestAPIkey" )
    .when().get("https://api.openweathermap.org/data/2.5/weather")
    .then()
    .statusCode(200)
    .log().body();
}*/

// OAuth 2.0 Authentication
@Test
void OAuth2Auth(){   

    String ClientId = "YOUR_CLIENT_ID";
    String ClientSecret = "YOUR_CLIENT_SECRET";
    String tokenUrl = "https://api.imgur.com/oauth2/token";
    String redirectUri = "YOUR_REDIRECT_URI";
    String authorizationCode = "YOUR_AUTHORIZATION_CODE"; // get it from postman or browser after user authorization

String token =given()
    .formParam("client_id", ClientId)
    .formParam("client_secret", ClientSecret)
    .formParam("grant_type", "authorization_code")
    .formParam("redirect_uri", redirectUri)
    .formParam("code", authorizationCode)
.when()
    .post(tokenUrl)
.then()
    .extract().jsonPath().getString("access_token");


given()
    .auth().oauth2(token)
.when()
    .get("https://api.imgur.com/3/account/me")
.then()
    .statusCode(200)
    .log().body();
}


    public static void main(String[] args) {
        Authentications auth = new Authentications();
        auth.basicAuth();
        auth.basicPreemptiveAuth();
        auth.digestAuth();
        //auth.bearerTokenAuth(); 
        //auth.apiKeyAuth();
        auth.OAuth2Auth();
    }
}
