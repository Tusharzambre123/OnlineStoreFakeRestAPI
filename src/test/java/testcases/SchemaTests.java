package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import payloads.Payload;
import pojo.Cart;
import pojo.Product;
import pojo.User;
import routes.Routes;

public class SchemaTests extends BaseClass
{
	
	// Test to validate product schema
    @Test(priority=1)
    public void testValidateProductSchema()
    {
    	
       Product newProduct =	Payload.productPayload();
       
    	given()
    	      .contentType(ContentType.JSON)
    	      .body(newProduct)
    	
    	.when()
    	      .post(Routes.CREATE_PRODUCT)
    	
    	.then()
    	      .statusCode(201)
    	      .log().body()
    	      .body("id",notNullValue())
    	      .body("title",equalTo(newProduct.getTitle()))	      
    	      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json")); // Validate product schema
    }
    
    // Test to validate cart schema
    @Test(priority=2)
    public void testValidateCartSchema() {
        
    	//Cart newCart=Payload.cartPayload(1); //Passing userId is 1
    	
    	int userId = configReader.getIntProperty("userId");
    	Cart newCart=Payload.cartPayload(userId); //Passing userId is 1
    	
    	
    	given()
            .contentType(ContentType.JSON)
            .body(newCart)
            .when()
                .post(Routes.CREATE_CART)
            .then()
                .statusCode(201)
                .log().body()
                .body("id", notNullValue()) // Validate that the cart ID in response is not null
                .body("userId", notNullValue()) // Validate that the user ID in response is not null
    			.body("products.size()", greaterThan(0))
    			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json")); // Validate product schema
          }
    
    // Test to validate user schema
     @Test(priority=3)
	public void testValidateUserSchema()
	{
	   User userPayload = Payload.userPayload();
	
		given()
		      .contentType(ContentType.JSON)
		      .body(userPayload)
		
		.when()
		      .post(Routes.CREATE_USER)
		
		.then()
		      .statusCode(201)
		      .log().body()
		      .body("id", notNullValue())
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
	 }
    

}
