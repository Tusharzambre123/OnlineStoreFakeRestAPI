package testcases;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.Login;
import routes.Routes;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseClass
{
	
	// Test - Login with Invalid credentials
	@Test(priority=1)
	public void testWithInvalidUserLogin()
	{
		
	   Login newLogin =	Payload.loginPayload();
		
		given()
		      .contentType(ContentType.JSON)
		      .body(newLogin)
		
		.when()
		      .post(Routes.AUTH_LOGIN)
		
		.then()
		      .statusCode(401) // Expecting 401 for Unathorized access
		      .body(equalTo("username or password is incorrect")) // Validate message is response body.
		      .log().body();
	}
	
	   // Test - Login with valid credentials
		@Test(priority=2)
		public void testWithValidUserLogin()
		{
			
		   String username = configReader.getProperty("username");
		   String password = configReader.getProperty("password");
		   
		   Login newLogin = new Login(username,password);
			
			given()
			      .contentType(ContentType.JSON)
			      .body(newLogin)
			
			.when()
			      .post(Routes.AUTH_LOGIN)
			
			.then()
			      .statusCode(201) // Expecting 401 for Unathorized access
			      .statusLine(containsString("Created")) // Validate message is response body.
			      .body("token", notNullValue())  // Validate token field should be present in response body
			      .log().body();
		}
	
	
	
	

}
