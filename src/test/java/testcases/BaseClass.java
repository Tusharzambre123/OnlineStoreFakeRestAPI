package testcases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import routes.Routes;
import utils.ConfigReader;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class BaseClass 
{
	
	//private static ThreadLocal<io.restassured.specification.RequestSpecification> requestSpec = new ThreadLocal<>();
	ConfigReader configReader;
	
	
	RequestLoggingFilter requestLoggingFilter;
	ResponseLoggingFilter responseLoggingFilter;
	
	
	@BeforeClass
	public void setup() throws FileNotFoundException
	{
		//System.out.println("Setup started..........");
		RestAssured.baseURI=Routes.BASE_URL;
		configReader = new ConfigReader();
		
		// Setup filters for logging
		FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.txt");
		PrintStream log = new PrintStream(fos, true);
		requestLoggingFilter = new RequestLoggingFilter(log);
		responseLoggingFilter = new ResponseLoggingFilter(log);
		RestAssured.filters(requestLoggingFilter, responseLoggingFilter);
//		
		    //System.out.println("Setup started.......... Thread: " + Thread.currentThread().getId());

		    configReader = new ConfigReader();

//		    // Logging setup
//		    FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.txt");
//		    PrintStream log = new PrintStream(fos, true);
//
//		    requestLoggingFilter = new RequestLoggingFilter(log);
//		    responseLoggingFilter = new ResponseLoggingFilter(log);
//
//		    // Create thread-safe RequestSpecification
//		    io.restassured.specification.RequestSpecification req = RestAssured
//		            .given()
//		            .baseUri(Routes.BASE_URL)
//		            .filter(requestLoggingFilter)
//		            .filter(responseLoggingFilter);
//		    requestSpec.set(req);
		
	}
	
//	@BeforeMethod
//	public void setup() throws FileNotFoundException
//	{
//	    System.out.println("Setup started.......... Thread: " + Thread.currentThread().getId());
//
//	    FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging_" 
//	            + Thread.currentThread().getId() + ".txt");
//
//	    PrintStream log = new PrintStream(fos, true);
//
//	    RequestLoggingFilter requestLoggingFilter = new RequestLoggingFilter(log);
//	    ResponseLoggingFilter responseLoggingFilter = new ResponseLoggingFilter(log);
//
//	    RequestSpecification req = RestAssured
//	            .given()
//	            .baseUri(Routes.BASE_URL)
//	            .filter(requestLoggingFilter)
//	            .filter(responseLoggingFilter);
//
//	    requestSpec.set(req);
//	}
	
//	public io.restassured.specification.RequestSpecification getRequestSpec() {
//	    return requestSpec.get();
//	}
	
//	public RequestSpecification getRequestSpec() {
//	    return requestSpec.get();
//	}
	
	// Helper methods to check if a list is sorted in descending order
	boolean isSortedDescendingOrder(List<Integer> list)
	{
		 for(int i=0;i<list.size()-1;i++)
		 {
			 if(list.get(i)<list.get(i+1))
			 {
				 return false;
			 }
		 }
		  return true;
	}
	
	// Helper methods to check if a list is sorted in ascending order
		boolean isSortedAscendingOrder(List<Integer> list)
		{
			 for(int i=0;i<list.size()-1;i++)
			 {
				 if(list.get(i)>list.get(i+1))
				 {
					 return false;
				 }
			 }
			  return true;
		}
		
		//Helper method to check dates fall within the specified range

		 public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		    
		    public boolean validateCartDatesWithinRange(List<String> cartDates, String startDate, String endDate) {
		       
		    	LocalDate start = LocalDate.parse(startDate, FORMATTER);
		    	
		        LocalDate end = LocalDate.parse(endDate, FORMATTER);

		        for (String dateTime : cartDates) 
		        	{
		            LocalDate cartDate = LocalDate.parse(dateTime.substring(0, 10), FORMATTER);
		            if (cartDate.isBefore(start) || cartDate.isAfter(end)) {
		                return false; // Immediately return false if any cart date is out of range
		            }
		        }
		        return true; // All dates are within range
		    }

}
