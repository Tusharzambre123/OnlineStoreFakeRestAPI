package testcases;

import org.testng.SkipException;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Product;
import routes.Routes;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
import static org.hamcrest.MatcherAssert.assertThat;

public class ProductTests extends BaseClass
{
	
	// To get/retrieve the all product list -
	@Test(priority=1)
	public void testGetAllProducts()
	{
        // throw new SkipException("Skipping this test intentionally......");
		
		// Below code will not be execute
		given()
		
		.when()
		      .get(Routes.GET_ALL_PRODUCTS)
		
		.then()
		       .statusCode(200)
		       .body("size()", greaterThan(1))
		       .log().body();	
	}
	
	@Test(priority=2)
	public void testGetSingleProductById()
	{
		int productId = configReader.getIntProperty("productId");
		
        given()
              .pathParam("id", productId)
		
		.when()
		      .get(Routes.GET_PRODUCT_BY_ID)
		
		.then()
		       .statusCode(200)
		       .log().body();	
	}
	
	
	// Retrive limited number of products -
	@Test(priority=3)
	public void testGetLimitedProducts()
	{
		
		given()
              .queryParam("limit", 3)
              //pathParam("limit",3)
	
	   .when()
	          .get(Routes.GET_PRODUCT_WITH_LIMIT) // route URL should be - /products?limit={asc} for path parameters
	
	   .then()
	         .statusCode(200)
	         .body("size()", equalTo(3))
	          .log().body();
	}
	
	// Test to retrieve products sorted in descending order
	@Test(priority=4)
	public void testGetSortedProductsDscOrder()
	{
		
		Response response =   
		given()
               .pathParam("order","desc")

       .when()
             .get(Routes.GET_PRODUCTS_SORTED) // route URL should be - /products?limit={asc} for path parameters

       .then()
             .statusCode(200)
             .extract().response();
		
	  List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
	  assertThat(isSortedDescendingOrder(productIds), is(true));      
	}

	// Test to retrieve products sorted in ascending order
	    @Test(priority=5)
		public void testGetSortedProductsAscOrder()
		{
			
			Response response =   
			given()
	               .pathParam("order","asc")

	       .when()
	             .get(Routes.GET_PRODUCTS_SORTED) // route URL should be - /products?limit={asc} for path parameters

	       .then()
	             .statusCode(200)
	             .extract().response();
			
		  List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
		  assertThat(isSortedAscendingOrder(productIds), is(true));      
	    }
	    
	    // Test to get the category products(All products)
	    @Test(priority=6)
	    public void testGetAllCategoryProducts()
	    {
	    	
	    	given()
	    	
	    	.when()
	    	       .get(Routes.GET_ALL_PRODUCTS)
	    	
	    	.then()
	    	       .statusCode(200)
	    	       .body("size()", greaterThan(0));
	    }
	    
	    // Test to get products by category
	    @Test(priority=7)
	    public void testGetProductsByCategory()
	    {
	    	given()
	    	       .pathParam("category", "electronics")
	    	
	    	.when() 
	    	       .get(Routes.GET_PRODUCTS_BY_CATEGORY)
	    	
	    	.then()
	    	      .statusCode(200)
	    	      .body("category", everyItem(notNullValue()))
	    	      .body("category", everyItem(equalTo("electronics")))
	    	      .log().body();    	
	    }
	    
	    // Test to create new product
	    @Test(priority=8)
	    public void testCreateNewProduct()
	    {
	    	
	       Product newProduct =	Payload.productPayload();
	    	
	       int productId =
	       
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
	    	      .extract().jsonPath().getInt("id"); // extracting id from the repsonse body.
	              
	       
	          System.out.println(productId);
	    	
	    }
	    
	    // Test to update the existing product
	    @Test(priority=9)
	    public void testUpdateExistingProduct()
	    {
	    	Product updatedPayload = Payload.productPayload();
	    	int productId = configReader.getIntProperty("productId");
	    	
	    	given()
	    	      .contentType(ContentType.JSON) // convert POJO format into JSON Format
	    	      .body(updatedPayload)
	    	      .pathParam("id", productId)
	    	      
	    	.when()
	    	      .put(Routes.UPDATE_PRODUCT)
	    	
	    	.then()
	    	      .statusCode(200)
	    	      .body("title", equalTo(updatedPayload.getTitle()))
	    	      .log().body();
	    }
	    
	    // Test to delete the existing product
	    @Test(priority=10)
	    public void testDeleteExistingProduct()
	    {

	    	int productId = configReader.getIntProperty("productId");
	    	
	    	given()
	    	      .pathParam("id", productId)
	    	      
	    	.when()
	    	      .delete(Routes.UPDATE_PRODUCT)
	    	
	    	.then()
	    	      .statusCode(200)
	    	      .log().body();
	    }

}
