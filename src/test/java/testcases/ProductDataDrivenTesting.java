package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class ProductDataDrivenTesting extends BaseClass 
{
	
	@Test(dataProvider="jsonDataProvider", dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct_UsingJSONData(Map<String, String> data)
	{
		   String title = data.get("title");
		   double price = Double.parseDouble(data.get("price"));
		   String description = data.get("description");
		   String image = data.get("image");
		   String category = data.get("category");
		   
		   Product newProduct = new Product(title,price,description,image,category);
		   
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
			              
			       
			          System.out.println("New Product ID Is : "+productId);	
	}
	
	@Test(dataProvider="csvDataProvider", dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct_UsingCSVData(Map<String, String> data)
	{
	    String title = data.get("title");
	    double price = Double.parseDouble(data.get("price"));
	    String description = data.get("description");
	    String image = data.get("image");
	    String category = data.get("category");

	    // create product object - 
	    Product newProduct = new Product(title, price, description, image, category);

	    int productId =
	        given()
	            .contentType(ContentType.JSON)
	            .body(newProduct)
	        .when()
	            .post(Routes.CREATE_PRODUCT)
	        .then()
	            .statusCode(201)
	            .log().body()
	            .body("id", notNullValue())
	            .body("title", equalTo(newProduct.getTitle()))
	            .extract().jsonPath().getInt("id");

	    System.out.println("New Product ID Is : " + productId);
	}
	
	@Test(dataProvider="excelDataProvider", dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct_UsingExcelData(Map<String, String> data)
	{
	    String title = data.get("title");
	    double price = Double.parseDouble(data.get("price"));
	    String description = data.get("description");
	    String image = data.get("image");
	    String category = data.get("category");

	    // create product object - 
	    Product newProduct = new Product(title, price, description, image, category);

	    int productId =
	        given()
	            .contentType(ContentType.JSON)
	            .body(newProduct)
	        .when()
	            .post(Routes.CREATE_PRODUCT)
	        .then()
	            .statusCode(201)
	            .log().body()
	            .body("id", notNullValue())
	            .body("title", equalTo(newProduct.getTitle()))
	            .extract().jsonPath().getInt("id");

	    System.out.println("New Product ID Is : " + productId);
	}

}
