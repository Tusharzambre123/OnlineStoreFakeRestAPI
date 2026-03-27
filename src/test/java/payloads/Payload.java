package payloads;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import com.github.javafaker.Faker;
import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.User;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class Payload 
{
	
	private static final Faker faker = new Faker();
	private static final String categories[]= {"electronics","furniture","clothing","books","beauty"};
	
	private static final Random random = new Random();
	
	// payload for Product
	public static Product productPayload()
	{
		 String name = faker.commerce().productName();
		 double price = Double.parseDouble(faker.commerce().price());
		 String description=faker.lorem().sentence();
		 String imageUrl="https://i.pravatar.cc/100";
		 String category=categories[random.nextInt(categories.length)];
		 
		 return new Product(name,price,description,imageUrl,category);
	}
	
	   // payload for User
		public static User userPayload()
		{
			   // Name 
			   String firstname = faker.name().firstName();
			   String lastname = faker.name().lastName();
			   
			   Name name = new Name(firstname,lastname);
			   
			   // Geolocation -
			   String latitude = faker.address().latitude();
			   String longitude = faker.address().longitude();
			   
			   Geolocation geolocation = new Geolocation(latitude, longitude);
			   
			   // Address 
			    String city = faker.address().city();
			    String street = faker.address().streetName();
			    int number = random.nextInt(100);
			    String zipcode = faker.address().zipCode();
			    
			    Address address = new Address(city, street, number,zipcode,geolocation);
			    
			    // User -
			    String email = faker.internet().emailAddress();
			    String username = faker.name().username();
			    String password = faker.internet().password();
			    
			   // Phone number -
		        String phoneNumber = faker.phoneNumber().cellPhone();
			    
			   User user = new User(email,username,password,name,address, phoneNumber);
			     
			   return user;
		}
		
		 // Cart
//		public static Cart cartPayload(int userId)
//		{
//			List<CartProduct> products = new ArrayList<>();
//			
//			int productId = random.nextInt(100);
//			int quantity = random.nextInt(10)+1;
//			
//			CartProduct cartProduct = new CartProduct(productId, quantity);
//			products.add(cartProduct);
//			
//		   return new Cart(userId, new Date(), products);
//		}
		
		//Cart
		public static Cart cartPayload(int userId) {
	        List<CartProduct> products = new ArrayList<>();
	        
	        
	        // Adding one random product to the cart
	        int productId = random.nextInt(100);
	        int quantity = random.nextInt(10) + 1;
	               
	        CartProduct cartProduct= new CartProduct(productId, quantity);
	        products.add(cartProduct);

	        
	        //new Date()  ----> Returns date like  Wed Feb 19 13:17:45 IST 202
	        // We need to convert this to "yyyy-MM-dd" format in String 
	        
	         SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);// Define output date format
	         String date = outputFormat.format(new Date());//Converting to String
		    
	        return new Cart(userId, date, products);
	    }
		
		// Login -
		public static Login loginPayload()
		{
			String username = faker.name().username();
			String password = faker.internet().password();
			
			Login login = new Login(username,password);
			
			return login;
		}

}

