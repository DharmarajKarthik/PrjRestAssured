import java.util.Map;

import static org.hamcrest.Matchers.notNullValue;

import static io.restassured.RestAssured.given;
import io.restassured.http.Cookie;
import io.restassured.response.Response;

public class Cookies {
    void getCookies(){
    Response response = given()
    .when()
        .get("https://www.google.com/")
    .then()
        .log().cookies()
        .cookie("NID", notNullValue())
        .extract().response();

    String cookieValue = response.getCookie("NID");
    System.out.println("NID Cookie Value: " + cookieValue);

    Map<String, String> AllCookies = response.getCookies();
    for(String key : AllCookies.keySet()){
    System.out.println("Cookie Name: " + key + ", Cookie Value: " + AllCookies.get(key));

    System.out.println("-----------------Detailed Cookies------------------");
    
    Cookie cookieDetail = response.getDetailedCookie("AEC");
    System.out.println(cookieDetail);

    System.out.println(cookieDetail.hasExpiryDate());
    System.out.println(cookieDetail.getExpiryDate());
    System.out.println(cookieDetail.hasValue());
    System.out.println(cookieDetail.getValue());
System.out.println(cookieDetail.isSecured());
    }
}

public static void main(String[] args) {
    Cookies cookies = new Cookies();
    cookies.getCookies();
}
}
