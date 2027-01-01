package GraphQL;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;


public class GraphQL_MutationTests {

	  private static final String BASE_URL = "https://hasura.io/learn/graphql";
	   private static final String AUTH_TOKEN = "Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCIsImtpZCI6Ik9FWTJSVGM1UlVOR05qSXhSRUV5TURJNFFUWXdNekZETWtReU1EQXdSVUV4UVVRM05EazFNQSJ9.eyJodHRwczovL2hhc3VyYS5pby9qd3QvY2xhaW1zIjp7IngtaGFzdXJhLWRlZmF1bHQtcm9sZSI6InVzZXIiLCJ4LWhhc3VyYS1hbGxvd2VkLXJvbGVzIjpbInVzZXIiXSwieC1oYXN1cmEtdXNlci1pZCI6ImF1dGgwfDY3ODBhNjI1NGY0YTc3Y2QzOTRkYTc2MCJ9LCJuaWNrbmFtZSI6InBhdmFub2x0cmFpbmluZyIsIm5hbWUiOiJwYXZhbm9sdHJhaW5pbmdAZ21haWwuY29tIiwicGljdHVyZSI6Imh0dHBzOi8vcy5ncmF2YXRhci5jb20vYXZhdGFyLzIwOGM0NDU1ZTE5OWYxNzNkZjcyZTA4ZjViNzMyN2IwP3M9NDgwJnI9cGcmZD1odHRwcyUzQSUyRiUyRmNkbi5hdXRoMC5jb20lMkZhdmF0YXJzJTJGcGEucG5nIiwidXBkYXRlZF9hdCI6IjIwMjUtMDItMDZUMDQ6MzM6MzcuMDIzWiIsImlzcyI6Imh0dHBzOi8vZ3JhcGhxbC10dXRvcmlhbHMuYXV0aDAuY29tLyIsImF1ZCI6IlAzOHFuRm8xbEZBUUpyemt1bi0td0V6cWxqVk5HY1dXIiwic3ViIjoiYXV0aDB8Njc4MGE2MjU0ZjRhNzdjZDM5NGRhNzYwIiwiaWF0IjoxNzM4OTM5Mjc2LCJleHAiOjE3Mzg5NzUyNzYsInNpZCI6IlA5Z3hqUTIyVUk5WmtJdENEV20tUi1pWHJ5V2IxbnpCIiwiYXRfaGFzaCI6IkotRHFpYl9tYWtSVWtfT0hLWktmNVEiLCJub25jZSI6InRYS2p1T2RiUUR-a0xhLURJWkRZTC53Vlp0bThDdlRFIn0.cK2nVjhPf8Ayg5Ez0amK3pV_QUY6pg58cLvFWGzpxd2QkymqMQRjAcK55gGuqiDsNgG20LmVwOXQ0tohrGbE1x6ddY7PQ42oN_IOhZyH8rnCaplMVqNcrYH6oVeBH8Qv4a1bwqigPI5L91oR7YYUhZiHI3HElmuIYkWFWM69OSdqNKbkXR7vAXvxLHxUuuyBy1YCINvNMROD-eRbSHlbg0791iMDUeLg93z6eULzEcxcI9vGhn7FC10yV1i-u9v1YPOBxdvOtI2xkJITXQFZJBhryI-fBVMmBdyyeTfMbO5TuonsUdHCkFqRs5xVN4dRyVTTDgS06Aekirkvq-NO-Q";
	
	   static int insertedTodoId;
	   
	   @Test(priority=1)
	   public void testInsertToDo()
	   {
		   String insertMutation="{\r\n"
		   		+ "  \"query\": \"mutation { insert_todos(objects: [{title: \\\"sdet\\\"}]) { affected_rows returning { id created_at title } } } \"\r\n"
		   		+ "}";
			   
			   
			   Response response=given()
			   		.contentType(ContentType.JSON) //.contentType("application/json")
			   		.header("Authorization",AUTH_TOKEN)
			   		.body(insertMutation)
			   	.when()	
			   		.post(BASE_URL)
			   
			   .then()
			   		.statusCode(200)
			   		.extract().response();
			   
			   //Extract the response body
			   String responseBody=response.body().asString();
			   System.out.println("Insert mutation response:  "+responseBody);
			   			   
			   //Extract the ID of the inserted to (use it for updation and deletion)
			   insertedTodoId=response.jsonPath().getInt("data.insert_todos.returning[0].id");
			   System.out.println("Inserted to do ID: "+ insertedTodoId);
			   
			   //Validate that the title of teh inserted to do is "sdet"
			   String insertedTitle=response.jsonPath().getString("data.insert_todos.returning[0].title");
			   assertThat(insertedTitle, is("sdet"));
			   
	   }
	   
	   
	   @Test(dependsOnMethods="testInsertToDo")
	  public void testUpdateTodo()
	  {
		  String updateMutation="{\r\n"
		  		+ "  \"query\": \"mutation { update_todos(where: {id: {_eq: "+insertedTodoId+"}}, _set: {title: \\\"sdetqa\\\", is_completed: true}) { affected_rows returning { id title is_completed } } } \"\r\n"
		  		+ "}";
		  
		  Response response=given()
		  	.contentType(ContentType.JSON) //.contentType("application/json")
	   		.header("Authorization",AUTH_TOKEN)
	   		.body(updateMutation)
		  .when()
		  		.post(BASE_URL)
		  .then()
		  	.statusCode(200)
		  	.extract().response();
		  
		  //Extract and print updated body
		  String responseBody=response.body().asString();
		  System.out.println(responseBody);
		  
		  //validate title is updated or not
		  String updatedTitle=response.jsonPath().getString("data.update_todos.returning[0].title");
		  boolean isCompleted=response.jsonPath().getBoolean("data.update_todos.returning[0].is_completed");
		  
		  assertThat(updatedTitle, is("sdetqa"));
		  assertThat(isCompleted, is(true));
		  
	  }
	   
	   

	    @Test(dependsOnMethods="testUpdateTodo")
	    public void testDeleteTodo() {
	       
	    	String deleteMutation = "{\r\n"
	    			+ "  \"query\": \"mutation { delete_todos(where: {id: {_eq:"+insertedTodoId+"} }) { affected_rows returning { title } } } \"\r\n"
	    			+ "}";

	        // Send the request and validate the response
	        Response response = 
	        		
	        		given()
	                 .contentType(ContentType.JSON)
		                .header("Authorization", AUTH_TOKEN)
		                .body(deleteMutation)
		             .when()
	                	.post(BASE_URL)
	                .then()
	            		.statusCode(200)
	            		.extract().response();

	        // Extract the response body
	        String responseBody = response.body().asString();
	        System.out.println("Delete Response: " + responseBody);

	        // Validate that the todo is deleted
	        int affectedRows = response.jsonPath().getInt("data.delete_todos.affected_rows");
	        assertThat(affectedRows, is(1));
	    }
	   
	   	   
	   
}
