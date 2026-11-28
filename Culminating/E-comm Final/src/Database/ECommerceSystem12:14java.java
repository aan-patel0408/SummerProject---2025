//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;

public class ECommerceSystem12:14{
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Welcome message
        System.out.println("Welcome to Neon! An E-Commerce Syste to buy your electronics.");
        
        String userType = userType(scanner);
	

	}
	
	
	//Purpose:  Determines if the user is a customer or the manager and routes them accordingly
	//Pre: N/A
	//Post: Returns "Customer" or "Manager" based on user input.
	public static String userType(Scanner scanner) {
	    System.out.println("Are you a Customer or Manager? (Enter 'Customer' or 'Manager')");
	    String type = scanner.nextLine();
		return type;
	}
}
