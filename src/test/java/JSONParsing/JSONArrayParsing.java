package JSONParsing;

import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;

public class JSONArrayParsing {
    
    @Test
    static void ArrayJsonRespBody(){

       ResponseBody respBody =  given()
        .when()
            .get("https://localhost:3000/employees")
        .then()
            .statusCode(200)
            .extract().response().body();

             JsonPath jsonpath = new JsonPath(respBody.toString());

            int totalrecords = jsonpath.getInt("size()");

            // Print all the details of the employee
		for(int i=0;i<totalrecords;i++)
		{
			String firstName=jsonpath.getString("["+i+"].first_name");
			String lastName=jsonpath.getString("["+i+"].last_name");
			String email=jsonpath.getString("["+i+"].email");
			String gender=jsonpath.getString("["+i+"].gender");
			System.out.println(firstName+" "+lastName+"  "+email+"  "+gender);
		}
		
		//Search for an employee name "Steve" in the list
		boolean status=false;
		
		for(int i=0;i<totalrecords;i++)
		{
			String firstName=jsonpath.getString("["+i+"].first_name");
			if(firstName.equals("Steve"))
			{
				status=true;
				break;
			}
		}
		
		assertThat(status, is(true));
    }
        public static void main(String[] args){
            JSONArrayParsing.ArrayJsonRespBody();
    }
}
