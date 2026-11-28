//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class ECommerceSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> cart = new ArrayList<>();
        
        // Welcome message
        System.out.println("Welcome to Neon! An E-Commerce System to buy your electronics.");
        
        logIn(scanner);  // Log in the user
		Catalogue();  // Display the product catalog after login
		AddToCart(cart);
    }
    
    // login Method logic
    public static void logIn(Scanner scanner) {
        System.out.println("Are you a Customer? (Enter 'Y' or 'N')");
        String userType = scanner.nextLine();

        if (userType.equalsIgnoreCase("Y")) {
            System.out.println("Are you a new or returning customer? (Enter 'N' or 'R')");
            String customerType = scanner.nextLine();

            if (customerType.equalsIgnoreCase("N")) {
                newCustomer(scanner); // Call newCustomer method 
            } 
            else if (customerType.equalsIgnoreCase("R")) {
                System.out.println("Please enter your Customer ID:");
                String customerID = scanner.nextLine();
                
                try {
                    if (isCustomerValid(customerID)) {
                        System.out.println("Welcome back! Your ID is valid.");
                    } else {
                        System.out.println("Invalid ID, please try again.");
                    }
                } catch (FileNotFoundException e) {
                    System.out.println("Error: customers.txt file not found.");
                }
            } else {
                System.out.println("Invalid option. Please restart the program.");
            }
        } else {
            System.out.println("Invalid input. Please restart the program.");
        }
    }
    
    //Purpose: Asks the new customer for their name and email, generates a random Customer ID, and stores this information in the customers.txt file.
    //Pre: The customers.txt file must exist or be created before the program runs.
    //Post: Adds the new customer's data as a new line in the customers.txt file
    public static void newCustomer(Scanner scanner) {
        // Ask customer for their name
        System.out.println("Please enter your name:");
        String name = scanner.nextLine();
        
        // Ask customer for their email
        System.out.println("Please enter your email:");
        String email = scanner.nextLine();
        
        // Generate a unique customer ID
        String customerId = "CUST" + (int) (Math.random() * 10000);

        // Display the new Customer ID
        System.out.println("Your new Customer ID is: " + customerId);

        // Append the new customer details to customers.txt 
        try {
            File file = new File("customers.txt");
            if (!file.exists()) {
                System.out.println("Error: customers.txt file does not exist. Please contact support.");
                return;
            }

            FileWriter fileWriter = new FileWriter(file, true); // Append mode
            PrintWriter printWriter = new PrintWriter(fileWriter);

            // Write the customer data in the format: ID,Name,Email
            printWriter.println(customerId + "," + name + "," + email);

            printWriter.close();

            System.out.println("Customer details added successfully.");
        } catch (IOException e) {
            System.out.println("Error: Unable to write to customers.txt.");
        }
    }

    //Purpose: Validate the returning customer by checking their Customer ID from the customers.txt file.
    //Pre: The customers.txt file (formatted correctly).
    //Post:  Returns true if the ID matches, otherwise, returns false.
    public static boolean isCustomerValid(String customerID) throws FileNotFoundException {
        String[][] customers = new String[50][3]; // 2D array to store customer data
        File file = new File("customers.txt");

        if (!file.exists()) {
            throw new FileNotFoundException("customers.txt does not exist.");
        }

        Scanner fileScanner = new Scanner(file);
        int i = 0;

        // Read the customers.txt file and populate the array
        while (fileScanner.hasNextLine() && i < customers.length) {
            String line = fileScanner.nextLine();
            String[] customerData = line.split(",");
            customers[i] = customerData;
            i++;
        }
        fileScanner.close();
        
        // Validate if the customer ID exists in the array
        for (int j = 0; j < i; j++) {
            if (customers[j][0].equals(customerID)) {
                return true; // ID found
            }
        }
        return false; // ID not found
    }
    
   
    public static void Catalogue() {
        try {
            File file = new File("catalogue.txt");
            Scanner fileScanner = new Scanner(file);

            System.out.println();
            System.out.println("--- Product Catalogue ---");

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: catalogue.txt file not found.");
        }
        
        //Cart();
    }
    
    
    public static void AddToCart(ArrayList<String> cart) {
    	//ArrayList<String> cart = new ArrayList<>();
    	
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("Do you want to buy any items listed in the catalogue?");
    	//String response = scanner.nextLine(); 
    	if ((scanner.nextLine()).equalsIgnoreCase("yes")){
    		System.out.println("Success");
    		boolean state = true;
    		while (state) {
    			System.out.println("in while loop");
    			
    			System.out.println("Enter the product ID of the item you want to add to your cart:");
                String productId = scanner.nextLine();
                
                System.out.println("How many items would you like to add to your cart?");
                int numItems = scanner.nextInt(); 
               
             // validate product ID
                if (isValidProduct(productId)) {
                	System.out.println("valid product");
                	// add to Cart
                    cart.add(productId);
                    System.out.println("Item added to your cart.");
                    
                    suggestions(productId, cart); // Call the suggestions method 
                    
                } else {
                	System.out.println("non-valid product");
                }
                try {
					ArrytoFile(cart);
				} catch (IOException e) {
					
					e.printStackTrace();
				}
    			state = false;
    		}
    		
    	}
    	else {
    		System.out.println("null");
    		
    	}
    }
    	

    // Check if the product ID is valid
    public static boolean isValidProduct(String productId) {
        try {
            File file = new File("catalogue.txt");
            Scanner fileScanner = new Scanner(file);
            

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] productData = line.split(",");
                
                if (productData[0].equals(productId)) {
                    fileScanner.close();
                    
                    return true;
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: catalogue.txt file not found.");
        }
        return false;
    }
    
   /* public static boolean FiletoArry(String filename) {
        try {
        	if (filename.equalsIgnoreCase("catalogue")) {
                File file = new File("catalogue.txt");
                Scanner fileScanner = new Scanner(file);
                System.out.println("In FiletoArry");

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] productData = line.split(",");
                    System.out.println("productData Length:" + productData.length);
                }
                fileScanner.close();
        	}
        	if (filename.equalsIgnoreCase("suggestions")) {
                File file = new File("suggestions.txt");
                Scanner fileScanner = new Scanner(file);
                System.out.println("In FiletoArry");

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] suggestionsData = line.split(",");
                    System.out.println("suggestionsData Length:" + suggestionsData.length);
                }
                
                fileScanner.close();
        	}
        } catch (FileNotFoundException e) {
            System.out.println("Error: catalogue.txt file not found.");
        }
        return false;
    }
    */
    
    public static void ArrytoFile(ArrayList<String> cart) throws IOException {
    	BufferedWriter outputWriter = null;
    	outputWriter = new BufferedWriter(new FileWriter("checkout.txt"));
    	for (String str : cart) {
    		outputWriter.write(str);
    		outputWriter.newLine();
    	}
    	outputWriter.flush();
    	outputWriter.close();
    }
    
    
   // Purpose: Suggest related items based on items added to the cart.
    //Pre: The catalogue.txt file with the productID
    //Post: Returns an array of suggested product names.

    public static String[] suggestions(String productID, ArrayList<String> cart) {
    	try {
    		System.out.println();
    		
    		
    		// Step 1: Read the file into an ArrayList
    		File file = new File("suggestions.txt");
            Scanner fileScanner = new Scanner(file);

            ArrayList<String> suggestionsList = new ArrayList<>();

            while (fileScanner.hasNextLine()) {
                suggestionsList.add(fileScanner.nextLine());
            }
            fileScanner.close();
           
  
                        
            String[] suggestionsArray = suggestionsList.toArray(new String[0]);
            int i = -1;

         
            if (productID.equals("101")) {
                i = 0;
	            } else if (productID.equals("102")) {
	                i = 1;
	            } else if (productID.equals("103")) {
	                i = 2;
	            } else if (productID.equals("104")) {
	                i = 3;
	            } else if (productID.equals("105")) {
	                i= 4;
	            } else {
	                System.out.println("No suggestions found for this Product ID.");
	                return suggestionsArray;
            }

            // Print suggestions for the corresponding product ID

            if (i >= 0 && i < suggestionsArray.length) {
            		System.out.println();
	                System.out.println("--- Suggestions for Product ID: " + productID + " ---");
	                String[] suggestedProducts = suggestionsArray[i].split(";"); // Split suggested products by ";"
	                for (String suggestion : suggestedProducts) {
	                    System.out.println(suggestion); // Display suggestions
	                }
	                
                }

                // Ask the user if they want to purchase any of the suggested products
                Scanner scanner = new Scanner(System.in);
                System.out.println("Would you like to purchase any of these suggested products? (yes/no)");
                String response = scanner.nextLine();

              if (response.equalsIgnoreCase("yes")) {
                    System.out.println("Enter the Product ID of the suggested item you want to add to your cart:");
                    String suggestedProductID = scanner.nextLine();

                    // Validate the suggested Product ID
                    if (isValidProduct(suggestedProductID)) {
                        cart.add(suggestedProductID);
                        System.out.println("Suggested item added to your cart.");
                    } else {
                        System.out.println("Invalid Product ID. Returning to main menu.");
                    }

            } else {
                System.out.println("Error: Invalid index for Product ID.");
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: suggestions.txt file not found.");
        }
		return null;
     
    }
    
    
    
}
    
 
  

   