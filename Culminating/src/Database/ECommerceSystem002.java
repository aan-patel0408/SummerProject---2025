//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class ECommerceSystem002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> cart = new ArrayList<>();
        String customerID= null;
        
        // Welcome message
        System.out.println("--------------------------------------------------------------");
        System.out.println("Welcome to Neon! An E-Commerce System to buy your electronics.");
        System.out.println("--------------------------------------------------------------");
        System.out.println("Please complete the following steps.");
        System.out.println("====================================");

        /// logIn(scanner);  // Log in the user
        
        System.out.println("Are you a Customer? (Enter 'Y' or 'N')");
        String userType = scanner.nextLine();
        final int VALID_MANAGER_ID = 3478;

        if (userType.equalsIgnoreCase("Y")) {
            System.out.println("Are you a new or returning customer? (Enter 'N' or 'R')");
            String customerType = scanner.nextLine();

            if (customerType.equalsIgnoreCase("N")) {
                newCustomer(scanner); // Call newCustomer method 
            } else if (customerType.equalsIgnoreCase("R")) {
                System.out.println("Please enter your Customer ID:");
                customerID = scanner.nextLine();
                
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
            if (userType.equalsIgnoreCase("N")) {
                
            	System.out.println("Are you the manager?"+" Enter 'Y' or 'N'");
                String response = scanner.nextLine();
                
                if (response.equalsIgnoreCase("Y")) {
                    System.out.println("Please enter your Customer ID:");
                    int managerID = scanner.nextInt();
                    
                    if (VALID_MANAGER_ID == managerID) {
                        System.out.println("Welcome back! Your ID is valid.");
                        manager(VALID_MANAGER_ID); // Manager method
                    } else {
                        System.out.println("Invalid ID, please try again.");
                    }
            	} else {
            		System.out.println("Invalid option. Please restart the program.");
            	}
                
                
            } else {
            	System.out.println("Invalid option. Please restart the program.");
            	
            }
        }
        
        while(true) {
    		Catalogue();  // Display the product catalog after login
    		AddToCart(cart);
    		System.out.println("Do you want to continue? (y/n)");
    		String name = scanner.nextLine();
    		if (name.equalsIgnoreCase("n")) {
    			break;
    		}    		
        }
        checkOut(customerID);
        logout();

    }
    
    // login Method logic
    public static void logIn(Scanner scanner) {
        System.out.println("Are you a Customer? (Enter 'Y' or 'N')");
        String userType = scanner.nextLine();
        final int VALID_MANAGER_ID = 3478;

        if (userType.equalsIgnoreCase("Y")) {
            System.out.println("Are you a new or returning customer? (Enter 'N' or 'R')");
            String customerType = scanner.nextLine();
         

            if (customerType.equalsIgnoreCase("N")) {
                newCustomer(scanner); // Call newCustomer method 
            } else if (customerType.equalsIgnoreCase("R")) {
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
            if (userType.equalsIgnoreCase("N")) {
                
            	System.out.println("Are you the manager?"+" Enter 'Y' or 'N'");
                String response = scanner.nextLine();
                
                if (response.equalsIgnoreCase("Y")) {
                    System.out.println("Please enter your Customer ID:");
                    int managerID = scanner.nextInt();
                    
                    if (VALID_MANAGER_ID == managerID) {
                        System.out.println("Welcome back! Your ID is valid.");
                        manager(VALID_MANAGER_ID); // Manager method
                    } else {
                        System.out.println("Invalid ID, please try again.");
                    }
            	} else {
            		System.out.println("Invalid option. Please restart the program.");
            	}
                
                
            } else {
            	System.out.println("Invalid option. Please restart the program.");
            	
            }
        }
    }
    
    //Purpose: Asks the new customer for their name and email, generates a random Customer ID, and stores this information in the customers.txt file.
    //Pre: The customers.txt file must exist or be created before the program runs.
    //Post: Adds the new customer's data as a new line in the customers.txt file
    public static void newCustomer(Scanner scanner) {
        
        System.out.println("Please enter your name:");
        String name = scanner.nextLine();
        
        
        System.out.println("Please enter your email:");
        String email = scanner.nextLine();
        
        
        String customerId = "CUST" + (int) (Math.random() * 10000);

        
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
                return true; 
            }
        }
        return false; 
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
        
        
    }
    
    //Purpose: Asks the user for purchases from the catalogue. Stores the input in checkOut.txt.
    //Pre: Array list, string cart

    public static void AddToCart(ArrayList<String> cart) {
    
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("Do you want to buy any items listed in the catalogue (yes/no)?");
    	 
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
                	String cartStr = null;
                	if (productId.equals("101")) {
                		cartStr = "101,Smartphone,699.99";
        	            } else if (productId.equals("102")) {
        	            	cartStr = "102,Laptop,1199.99";
        	            } else if (productId.equals("103")) {
        	            	cartStr = "103,Tablet,499.99";
        	            } else if (productId.equals("104")) {
        	            	cartStr = "104,Headphones,199.99";
        	            } else if (productId.equals("105")) {
        	            	cartStr = "105,Smartwatch,299.99";
        	            } else {
        	            	
        	            }
                    cart.add(cartStr +"," + numItems);
                    System.out.println("Item added to your cart.");
                    
                    //suggestions(productId, cart); // Call the suggestions method 
                    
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
    // Helper Method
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
    
    public static boolean displayValidSuggestions(String productID) {
        try {
            File file = new File("suggestions.txt");
            Scanner fileScanner = new Scanner(file);
            

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                //String[] suggestionData = line.split(";");
                
                String [] strtemp = line.split(":");
                for (String t : strtemp) {
                	System.out.println("strtemp:" + t);
                	if (t.equalsIgnoreCase(productID)) {
                		System.out.println("SUCCESS in isValidSuggestions22" + productID);
                		return true;
                	}
                }
                fileScanner.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: suggestions.txt file not found.");
        }
        return false;
    }
    
   public static boolean isValidSuggestions(String suggestionID) {
        try {
            File file = new File("suggestions.txt");
            Scanner fileScanner = new Scanner(file);
            

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] suggestionData = line.split(";");
                
                String [] strtemp = suggestionData[0].split(":");
                for (String t : strtemp) {
                	System.out.println("strtemp:" + t);
                	if (t.equalsIgnoreCase(suggestionID)) {
                		System.out.println("SUCCESS");
                		return true;
                	}
                }
                fileScanner.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: suggestions.txt file not found.");
        }
        return false;
    }
    
 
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

	                displayValidSuggestions(productID);
	                
	                //String[] suggestedProducts = suggestionsArray[i].split(":");
	                //for (String suggestion : suggestedProducts) {
	                //	System.out.print(suggestion+"");
	                //}
/*	                
	                for (String suggestion : suggestedProducts) {
	                    System.out.println(suggestion);
	                    if (suggestion.equalsIgnoreCase(productID)) {
	                    	System.out.println("Success:" + suggestion);
	                        
	                    	Scanner scanner = new Scanner(System.in);
	                        System.out.println("Would you like to purchase any of these suggested products? (yes/no)");
	                        String response = scanner.nextLine();
	                        
	                     // Validate the suggested Product ID
	                        if (isValidSuggestions22(suggestion)) {
	                        	
	                        }
	                    }
	                }
*/	                
                }

                // Ask the user if they want to purchase any of the suggested products
            /*
                Scanner scanner = new Scanner(System.in);
                System.out.println("Would you like to purchase any of these suggested products? (yes/no)");
                String response = scanner.nextLine();

              if (response.equalsIgnoreCase("yes")) {
                    System.out.println("Enter the Suggestion ID of the suggested item you want to add to your cart:");
                    String suggestedProductID = scanner.nextLine();

                    // Validate the suggested Product ID
                    // Debug
                    if (isValidSuggestions(suggestedProductID)) {
                        cart.add(suggestedProductID);
                        System.out.println("Suggested item added to your cart.");
                    } else {
                        System.out.println("Invalid Suggestion ID. Returning to main menu.");
                    }

	            } else {
	                System.out.println("Error: Invalid index for Suggestion ID.");
	            }
             */           
        } catch (FileNotFoundException e) {
            System.out.println("Error: suggestions.txt file not found.");
        }
		return null;
     
    }
    
 
   // Purpose: Totals the bill, applies discounts, generates a receipt, updates inventory, and logs purchases in purchaseHistory.txt.
    //Pre:  Text files inventory.txt, customers.txt, and purchaseHistory.txt must exist. 
   // Post: Updates inventory.txt, logs purchases in purchaseHistory.txt, and displays a receipt. 

    public static void checkOut(String customerID) {
        String purchaseHistoryFile = "purchaseHistory.txt";
        double totalCost = 0.0;
        double discountRate = 0.20; 
        double loyaltyDiscountRate = 0.10; 
        String validLoyaltyID = "1212";
        System.out.printf("checkOut:customerID::" + customerID);
        
        try {
           
            Scanner checkoutScanner = new Scanner(new File("checkout.txt"));
            System.out.println();
            System.out.println("---- Receipt ----");
            
            while (checkoutScanner.hasNextLine()) {
                String line = checkoutScanner.nextLine();
                String[] recipt = line.split(","); 
                String productID = recipt[0];
                int quantity = Integer.parseInt(recipt[3]);
                double price = Double.parseDouble(recipt[2]);

                double itemCost = price * quantity;
                totalCost += itemCost;

                System.out.printf("%s x%d: $%.2f\n", productID, quantity, itemCost);
            }
            checkoutScanner.close();
            
         
            double christmasDiscount = totalCost * discountRate;
            totalCost -= christmasDiscount;
            System.out.printf("Christmas Discount (20%%): -$%.2f\n", christmasDiscount);

           
            Scanner input = new Scanner(System.in);
            System.out.println();
            System.out.println("Do you have a Loyalty ID? (yes/no): ");
            if (input.nextLine().equalsIgnoreCase("yes")) {
                System.out.print("Enter your Loyalty ID: ");
                String loyaltyID = input.nextLine();
                
                if (loyaltyID.equals(validLoyaltyID)) {
                    double loyaltyDiscount = totalCost * loyaltyDiscountRate;
                    totalCost -= loyaltyDiscount;
                    System.out.printf("Loyalty Discount (10%%): -$%.2f\n", loyaltyDiscount);
                } else {
                    System.out.println("Invalid Loyalty ID. No additional discount applied.");
                }
            }
            
            System.out.printf("Final Total: $%.2f\n", totalCost);

            System.out.println();
            System.out.print("Confirm purchase? (yes/no): ");
            if (input.nextLine().equalsIgnoreCase("yes")) {
                System.out.println("Thank you for your purchase!");
                // logout();
                System.out.printf("::::historyfile:::", customerID, totalCost);
                
                // Log purchase in purchaseHistory.txt
                // PrintWriter historyWriter = new PrintWriter(new FileWriter(purchaseHistoryFile, true));
                // historyWriter.printf("%s,%.2f,%s\n", customerID, totalCost); 
                //historyWriter.close();
                System.out.println("Purchase history added.");
            } else {
                System.out.println("Purchase cancelled.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: checkout.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error: Could not write to file.");
        }
    }
    
    public static void logout() {
        Scanner input = new Scanner(System.in);
        System.out.print("Do you want to log out? (yes/no): ");
        String response = input.nextLine();

        if (response.equalsIgnoreCase("yes")) {
            System.out.println("You have successfully logged out. Good bye!");
           
        } else {
            System.out.println("Returning to main menu...");
            //Call program back to the catalogue method
        }
    }
    
    //Purpose: Displays the back-end interface for managing the website.
    // Pre: int Manager ID
    public static void manager(int managerID) {
        // Placeholder Manager ID for access validation
        final int VALID_MANAGER_ID = 3478; // Example valid ID

        // Validate Manager ID
        if (managerID != VALID_MANAGER_ID) {
            System.out.println("Invalid Manager ID. Access Denied.");
            return;
        }

        System.out.println("--- Inventory Management ---");
        File inventoryFile = new File("inventory.txt");

        if (!inventoryFile.exists()) {
            System.out.println("Error: inventory.txt file does not exist. Please contact support.");
            return;
        }
        try {
            List<String[]> inventory = new ArrayList<>();
            Scanner fileScanner = new Scanner(inventoryFile);

            // Read inventory from the file
            System.out.println("Current Inventory:");
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] productData = line.split(",");
                inventory.add(productData);

                String stockWarning = (Integer.parseInt(productData[3]) < 3) ? " (Low Stock!)" : "";
                System.out.println("Product ID: " + productData[0] + ", Name: " + productData[1] + ", Price: " 
                                   + productData[2] + ", Stock: " + productData[3] + stockWarning);
            }
            fileScanner.close();
            
         // Allow manager to update stock
            Scanner inputScanner = new Scanner(System.in);
            System.out.println("Would you like to update the stock? (yes/no)");
            String response = inputScanner.nextLine();
            
            if (response.equalsIgnoreCase("yes")) {
                while (true) {
                    System.out.println("Enter the Product ID to update stock (or type 'exit' to quit):");
                    String productID = inputScanner.nextLine();
                    
                    if (productID.equalsIgnoreCase("exit")) break;

                    boolean productFound = false;
                    for (String[] product : inventory) {
                        if (product[0].equals(productID)) {
                            System.out.println("Current Stock for " + product[1] + ": " + product[3]);
                            System.out.println("Enter the new stock amount:");
                            
                            int newStock = inputScanner.nextInt();
                            inputScanner.nextLine(); 
                            product[3] = String.valueOf(newStock);
                            productFound = true;
                            
                            System.out.println("Stock updated successfully!");
                            break;
                        }
                    }
                    
                    if (!productFound) {
                        System.out.println("Product ID not found. Please try again.");
                    }
                }
                PrintWriter writer = new PrintWriter(new FileWriter(inventoryFile));
                
                for (String[] product : inventory) {
                    writer.println(String.join(",", product));
                }
                writer.close();

                System.out.println("Inventory updated successfully.");
            }
        } catch (IOException e) {
            System.out.println("Error: Unable to read or write to inventory.txt.");
        }
        
        logout();
    }

} 

    

