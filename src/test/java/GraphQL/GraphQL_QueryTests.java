package GraphQL;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;

/**
 * GraphQL Testing with REST Assured
 * JSON Converter: https://datafetcher.com/graphql-json-body-converter
 * GraphQL queries must be wrapped in JSON format.
 */


public class GraphQL_QueryTests {

	   private static final String BASE_URL = "https://hasura.io/learn/graphql";
	   private static final String AUTH_TOKEN = "Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCIsImtpZCI6Ik9FWTJSVGM1UlVOR05qSXhSRUV5TURJNFFUWXdNekZETWtReU1EQXdSVUV4UVVRM05EazFNQSJ9.eyJodHRwczovL2hhc3VyYS5pby9qd3QvY2xhaW1zIjp7IngtaGFzdXJhLWRlZmF1bHQtcm9sZSI6InVzZXIiLCJ4LWhhc3VyYS1hbGxvd2VkLXJvbGVzIjpbInVzZXIiXSwieC1oYXN1cmEtdXNlci1pZCI6ImF1dGgwfDY3ODBhNjI1NGY0YTc3Y2QzOTRkYTc2MCJ9LCJuaWNrbmFtZSI6InBhdmFub2x0cmFpbmluZyIsIm5hbWUiOiJwYXZhbm9sdHJhaW5pbmdAZ21haWwuY29tIiwicGljdHVyZSI6Imh0dHBzOi8vcy5ncmF2YXRhci5jb20vYXZhdGFyLzIwOGM0NDU1ZTE5OWYxNzNkZjcyZTA4ZjViNzMyN2IwP3M9NDgwJnI9cGcmZD1odHRwcyUzQSUyRiUyRmNkbi5hdXRoMC5jb20lMkZhdmF0YXJzJTJGcGEucG5nIiwidXBkYXRlZF9hdCI6IjIwMjUtMDItMDZUMDQ6MzM6MzcuMDIzWiIsImlzcyI6Imh0dHBzOi8vZ3JhcGhxbC10dXRvcmlhbHMuYXV0aDAuY29tLyIsImF1ZCI6IlAzOHFuRm8xbEZBUUpyemt1bi0td0V6cWxqVk5HY1dXIiwic3ViIjoiYXV0aDB8Njc4MGE2MjU0ZjRhNzdjZDM5NGRhNzYwIiwiaWF0IjoxNzM4OTM5Mjc2LCJleHAiOjE3Mzg5NzUyNzYsInNpZCI6IlA5Z3hqUTIyVUk5WmtJdENEV20tUi1pWHJ5V2IxbnpCIiwiYXRfaGFzaCI6IkotRHFpYl9tYWtSVWtfT0hLWktmNVEiLCJub25jZSI6InRYS2p1T2RiUUR-a0xhLURJWkRZTC53Vlp0bThDdlRFIn0.cK2nVjhPf8Ayg5Ez0amK3pV_QUY6pg58cLvFWGzpxd2QkymqMQRjAcK55gGuqiDsNgG20LmVwOXQ0tohrGbE1x6ddY7PQ42oN_IOhZyH8rnCaplMVqNcrYH6oVeBH8Qv4a1bwqigPI5L91oR7YYUhZiHI3HElmuIYkWFWM69OSdqNKbkXR7vAXvxLHxUuuyBy1YCINvNMROD-eRbSHlbg0791iMDUeLg93z6eULzEcxcI9vGhn7FC10yV1i-u9v1YPOBxdvOtI2xkJITXQFZJBhryI-fBVMmBdyyeTfMbO5TuonsUdHCkFqRs5xVN4dRyVTTDgS06Aekirkvq-NO-Q";
	
	   //Fetch Users and Their Todos
	   //@Test(priority=1)
	   public void testFetchUsersAndTodos()
	   {
		   String graphqlQuery="{\r\n"
		   		+ "  \"query\": \"query { users { name todos { title } } }\"\r\n"
		   		+ "}";
		   
		   
		   given()
		   		.contentType(ContentType.JSON) //.contentType("application/json")
		   		.header("Authorization",AUTH_TOKEN)
		   		.body(graphqlQuery)
		   	.when()	
		   		.post(BASE_URL)
		   
		   .then()
		   		.statusCode(200)
		   		.body("data.users", hasSize(greaterThan(0)))
		   		.body("data.users[0].name", notNullValue())
		   		.body("data.users[0].todos",hasSize(greaterThanOrEqualTo(0)))
		   		.log().body();
		   
	   }
	   
	   //Fetch Limited Todos
	   //@Test(priority=2)
	   public void testFetchLimitedTodos()
	   {
		   String graphqlQuery="{\r\n"
		   		+ "  \"query\": \"query { todos(limit: 5) { id title } } \"\r\n"
		   		+ "}";
		   		   
		   given()
		   		.contentType(ContentType.JSON) //.contentType("application/json")
		   		.header("Authorization",AUTH_TOKEN)
		   		.body(graphqlQuery)
		   	.when()	
		   		.post(BASE_URL)
		   
		   .then()
		   		.statusCode(200)
		   		.body("data.todos", hasSize(lessThanOrEqualTo(5)))
		   		.body("data.todos[0].id", notNullValue())
		   		.body("data.todos[0].title", notNullValue())
		   		.log().body();
		   		
	   }
	   
	   
	   //Fetch Users with Recent Todos
	   //@Test(priority=3)
	   public void testFetchUsersWithRecentTodos()
	   {
		   String graphqlQuery="{\r\n"
		   		+ "  \"query\": \"query { users(limit: 2) { id name todos(order_by: {created_at: desc}, limit: 5) { id title } } } \"\r\n"
		   		+ "}";
		   		   
		   given()
		   		.contentType(ContentType.JSON) //.contentType("application/json")
		   		.header("Authorization",AUTH_TOKEN)
		   		.body(graphqlQuery)
		   	.when()	
		   		.post(BASE_URL)
		   
		   .then()
		   		.statusCode(200)
		   		.body("data.users", hasSize(2))
		   		.body("data.users[0].todos", hasSize(lessThanOrEqualTo(1)))
		   		.body("data.users[0].name",notNullValue())
		   		.log().body();
		   		
	   }
	   
	   
	 //Fetch Todos Using Variables
	  // @Test(priority=4)
	   public void testFetchTodosWithVariables()
	   {
		   String graphqlQuery="{\r\n"
		   		+ "  \"query\": \"query ($limit: Int!) { todos(limit: $limit) { id title } } \",\r\n"
		   		+ "  \"variables\": {\r\n"
		   		+ "    \"limit\": 5\r\n"
		   		+ "  }\r\n"
		   		+ "}";
		   		   
		   given()
		   		.contentType(ContentType.JSON) //.contentType("application/json")
		   		.header("Authorization",AUTH_TOKEN)
		   		.body(graphqlQuery)
		   	.when()	
		   		.post(BASE_URL)
		   
		   .then()
		   		.statusCode(200)
		   		.body("data.todos", hasSize(5))
	            .body("data.todos[0].id", notNullValue())
	            .body("data.todos[0].title", notNullValue())
		   		.log().body();
		   		
	   }
	   
	   
	   @Test(priority=5)
	   public void testFetchPublicTodos()
	   {
		   String graphqlQuery="{\r\n"
		   		+ "  \"query\": \"query { todos(where: {is_public: {_eq: true}}) { title is_public is_completed } } \"\r\n"
		   		+ "}";
		   		   
		   given()
		   		.contentType(ContentType.JSON) //.contentType("application/json")
		   		.header("Authorization",AUTH_TOKEN)
		   		.body(graphqlQuery)
		   	.when()	
		   		.post(BASE_URL)
		   
		   .then()
		   		.statusCode(200)
		   		.body("data.todos", hasSize(greaterThan(0)))
	            .body("data.todos[0].is_public",equalTo(true))
	            .body("data.todos[0].is_completed", notNullValue())
		   		.log().body();
		   		
	   }
	   
}





