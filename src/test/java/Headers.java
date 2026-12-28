import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import static io.restassured.RestAssured.given;
import io.restassured.http.Header;
import io.restassured.response.Response;

public class Headers {

    void getHeaders() {

        Response response = given()
            .when()
                .get("https://www.google.com/")
            .then()
                .log().headers()
                .header("Content-Type", containsString("text/html"))
                .header("Content-Type", notNullValue())
                .header("X-Frame-Options", equalTo("SAMEORIGIN"))
                .header("Server", equalTo("gws"))
                .extract().response();

        Iterable<Header> allHeaders = response.getHeaders();
System.out.println("-------------------- All Headers -------------------");
       // System.out.println(allHeaders);
       for (Header header : allHeaders) {
            System.out.println("Header Name: " + header.getName() + ", Header Value: " + header.getValue());
        }
    }

    public static void main(String[] args) {
        Headers headers = new Headers();
        headers.getHeaders();
    }
}