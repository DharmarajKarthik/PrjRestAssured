import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

public class schemaValidations {
    //JsonSchema validation
	@Test(priority=0)
	void testJsonSchema()
	{
		given()
		.when()
			.get("https://mocktarget.apigee.net/json")
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonSchema.json"));
		
	}

	
	
	//Xml schema/XSD validation

	@Test(priority=1)
	void testxmlSchema()
	{
		given()
		.when()
			.get("https://mocktarget.apigee.net/xml")
		.then()
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("xmlSchema.xsd"));
	}

    public static void main(String[] args) {
        schemaValidations schemaValidations = new schemaValidations();
        schemaValidations.testJsonSchema();
        schemaValidations.testxmlSchema();
    }
}
