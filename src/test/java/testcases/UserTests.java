package testcases;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;import pojo.User;
import routes.Routes;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
import static org.hamcrest.MatcherAssert.assertThat;

public class UserTests extends BaseClass
{

	// To get all the Users
	@Test(priority=1)
	public void testGetAllUsers()
	{
		
		given()
		
		
		.when()
		      .get(Routes.GET_ALL_USERS)
		
		.then()
		      .statusCode(200)
		      .log().body()
		      .body("size()", greaterThan(0))
		      .header("Content-Type","application/json; charset=utf-8")
		      .contentType(ContentType.JSON);
	}
	
	// To get user details by ID
	@Test(priority=2)
	public void testGetUserById()
	{
		  int userId = configReader.getIntProperty("userId");
		
		given()
		       .pathParam("id", userId)
		
		.when()
		      .get(Routes.GET_USER_BY_ID)
		
		.then()
		      .statusCode(200)
		      .log().body()
		      .body("size()", greaterThan(0))
		      .contentType(ContentType.JSON);
	}
	
	  // To get limited users
		@Test(priority=3)
		public void testGetUsersWithLimit()
		{
			
			given()
			       .pathParam("limit", 5)
			
			.when()
			      .get(Routes.GET_USERS_WITH_LIMIT)
			
			.then()
			      .statusCode(200)
			      .log().body()
			      .body("size()",equalTo(5))
			      .contentType(ContentType.JSON);
		}
		
		// Test to fetch the users sorted in Descending order 
		@Test(priority=4)
		public void testGetUsersSortedDescOrder()
		{
			Response response =
			
			given()
			       .pathParam("order", "desc")
			
			.when()
			       .get(Routes.GET_USERS_SORTED)
			
			.then()
			       .statusCode(200)
			       .log().body()
			       .extract().response();
			
		List<Integer> userIds =	response.jsonPath().getList("id", Integer.class);
		
		assertThat(isSortedDescendingOrder(userIds), is(true));
			
		}
		
		// Test to fetch the users sorted in Ascending order 
		@Test(priority=5)
		public void testGetUsersSortedAscOrder()
		{
			Response response =
			
			given()
			       .pathParam("order", "asc")
			
			.when()
			       .get(Routes.GET_USERS_SORTED)
			
			.then()
			       .statusCode(200)
			       .log().body()
			       .extract().response();
			
		List<Integer> userIds =	response.jsonPath().getList("id", Integer.class);
		
		assertThat(isSortedAscendingOrder(userIds), is(true));
			
		}
		
		// Test to create a new user
		@Test(priority=6)
		public void testCreateNewUser()
		{
		   User userPayload = Payload.userPayload();
			
		   int userid =
			
			given()
			      .contentType(ContentType.JSON)
			      .body(userPayload)
			
			.when()
			      .post(Routes.CREATE_USER)
			
			.then()
			      .statusCode(201)
			      .log().body()
			      .body("id", notNullValue())
			      .extract().jsonPath().getInt("id");
		 }
		
		     // Test to update a existing user
				@Test(priority=7)
				public void testUpdateNewUser()
				{
				   User updateUserPayload = Payload.userPayload();
				   
				 int userId = configReader.getIntProperty("userId");
					
					
					given()
					      .contentType(ContentType.JSON)
					      .pathParam("id", userId)
					      .body(updateUserPayload)
					
					.when()
					      .put(Routes.UPDATE_USER)
					
					.then()
					      .statusCode(200)
					      .log().body();
				 }
				
				// Test to delete a existing user
				@Test(priority=8)
				public void testDeleteNewUser()
				{
				   
				 int userId = configReader.getIntProperty("userId");
					
					
					given()
					      .contentType(ContentType.JSON)
					      .pathParam("id", userId)
					
					.when()
					      .delete(Routes.DELETE_USER)
					
					.then()
					       .statusCode(200)
					       .log().body();
				 }
	
}
