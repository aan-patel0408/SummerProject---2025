//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;

public class ECommerceSystem12:15{
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Welcome message
        System.out.println("Welcome to Neon! An E-Commerce System to buy your electronics.");
        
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
	
	//Purpose: Asks the new customer for their name and email, generates a random Customer ID, and stores this information in the customers.txt file.
	//Pre: The customers.txt file must exist or be created before the program runs.
	//Post: Adds the new customer's data as a new line in the customers.txt file
	public static void newCustomer() throws IOException {
		Scanner scanner = new Scanner(System.in);
		
		//Ask costumer for their name
		System.out.println("Please enter your name:");
		String name = scanner.nextLine();
		
		//Ask costumer for their email
		System.out.println("Please enter your email:");
		String email = scanner.nextLine();
	
		// Generate a unique customer ID
		String customerId = "CUST" + (int) (Math.random() * 10000);

		// Display the new Customer ID
		System.out.println("Your new Customer ID is: " + customerId);

		// Append the new customer details to customers.txt
		 //FileWriter fileWriter = new FileWriter("customers.txt", true); // Append mode
		 PrintWriter printWriter = new PrintWriter("customers.txt");

		 // Write the customer data in the format: ID,Name,Email
		 printWriter.println(customerId + "," + name + "," + email);

		 printWriter.close();

		    System.out.println("Customer details added successfully.");
		}
	
	//Purpose: Validate the returning customer by checking their Customer ID from the customers.txt file.
	//Pre: The customers.txt file (formatted correctly).
	//Post:  Returns true if the ID matches, otherwise, returns false.


	public static boolean isCustomerValid(String customerID) throws FileNotFoundException {
		String[][] customers = new String[2][3]; 

        // File file = new File("customers.txt");
        Scanner fileScanner = new Scanner("customers.txt");
        int i = 0;

        // Read the customers.txt file 
        while (fileScanner.hasNextLine() && i < customers.length) {
            String line = fileScanner.nextLine();
            String[] customerData = line.split(",");
            customers[i] = customerData;
            i++; 
        }
        fileScanner.close();
        
     // Validate if the customer ID exists in the array
        for (int j = 0; j < i; j++) {
            if (customers[j][0].equals(customerId)) {
                return true; 
            }
        }

        return false; 
    }
		
}

	



