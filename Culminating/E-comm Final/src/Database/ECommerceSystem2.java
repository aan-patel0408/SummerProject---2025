//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;

public class ECommerceSystem2 {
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

            if (customerType.equalsIgnoreCase("Ny")) {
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
            System.out.println("one");

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] productData = line.split(",");
                //System.out.println("two");
                if (productData[0].equals(productId)) {
                    fileScanner.close();
                    //System.out.println("three");
                    return true;
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: catalogue.txt file not found.");
        }
        return false;
    }
    
    public static boolean FiletoArry(String filename) {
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
    		System.out.println("---In suggestions ---");
    		System.out.println("--- ProductID :" + productID);
    		
    		// Step 1: Read the file into an ArrayList
    		File file = new File("suggestions.txt");
            Scanner fileScanner = new Scanner(file);

            ArrayList<String> suggestionsList = new ArrayList<>();

            while (fileScanner.hasNextLine()) {
                suggestionsList.add(fileScanner.nextLine());
            }
            fileScanner.close();
            
            for (int i = 0; i < suggestionsList.size(); i++) {
            	System.out.println(suggestionsList.get(i));
            }
                        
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
	                System.out.println("--- Suggestions for Product ID: " + productID + " ---");
	                String[] suggestedProducts = suggestionsArray[1].split(";"); // Split suggested products by ";"
	                
	                for (String suggestion : suggestedProducts) {
	                    System.out.println("Suggestion:" + suggestion); // Display suggestions
	                    String [] strhash = suggestion.split(",");
	                    for (String t : strhash) {
	                    	System.out.println("strhash:" + t);
	                    	if (t.equalsIgnoreCase(productID)) {
	                            Scanner scanner = new Scanner(System.in);
	                            System.out.println("Would you like to purchase any of these suggested products? (yes/no)");
	                            String response = scanner.nextLine();	                            
	                    	}
	                    }
                }

                // Ask the user if they want to purchase any of the suggested products
//                Scanner scanner = new Scanner(System.in);
//                System.out.println("Would you like to purchase any of these suggested products? (yes/no)");
//               String response = scanner.nextLine();
/*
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
               }
*/
            } else {
                System.out.println("Error: Invalid index for Product ID.");
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: suggestions.txt file not found.");
        }
		return null;     
    }
    
/*
    public static void checkOut(String customerID, Cart cart) {
        String inventoryFile = "inventory.txt";
        String purchaseHistoryFile = "purchaseHistory.txt";
        double totalCost = 0.0;
        double discountRate = 0.20; // 20% Christmas discount
        double loyaltyDiscountRate = 0.10; // 10% extra discount for loyalty customers
        String validLoyaltyID = "1212";
        
        Map<String, Integer> inventory = new HashMap<>();
        List<String> updatedInventory = new ArrayList<>();

        try {
            // 1. Load inventory into a Map
            Scanner invScanner = new Scanner(new File(inventoryFile));
            while (invScanner.hasNextLine()) {
                String line = invScanner.nextLine();
                String[] parts = line.split(",");
                inventory.put(parts[0], Integer.parseInt(parts[2])); // Product ID -> Quantity
                updatedInventory.add(line);
            }
            invScanner.close();

            // 2. Calculate total cost
            System.out.println("---- Receipt ----");
            for (CartItem item : cart.getItems()) {
                double itemCost = item.price * item.quantity;
                totalCost += itemCost;
                System.out.printf("%s x%d: $%.2f\n", item.name, item.quantity, itemCost);

                // Update inventory levels
                if (inventory.containsKey(item.productID)) {
                    int remainingStock = inventory.get(item.productID) - item.quantity;
                    if (remainingStock < 0) {
                        System.out.println("Error: Not enough stock for " + item.name);
                        return;
                    }
                    inventory.put(item.productID, remainingStock);
                } else {
                    System.out.println("Error: Product not found in inventory.");
                    return;
                }
            }

            // Apply Christmas discount

            double christmasDiscount = totalCost * discountRate;
            totalCost -= christmasDiscount;
            System.out.printf("Christmas Discount (20%%): -$%.2f\n", christmasDiscount);

            // Check for loyalty discount
            Scanner input = new Scanner(System.in);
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

            // System.out.printf("Final Total: $%.2f\n", totalCost);

            // 3. Confirm purchase
            
            System.out.print("Confirm purchase? (yes/no): ");
            if (input.nextLine().equalsIgnoreCase("yes")) {
                System.out.println("Thank you for your purchase!");

                // 4. Update inventory in file
                for (String line : updatedInventory) {
                    String[] parts = line.split(",");
                    if (inventory.containsKey(parts[0])) {
                        parts[2] = String.valueOf(inventory.get(parts[0])); // Update stock quantity
                    }
                    updatedInventory.set(updatedInventory.indexOf(line), String.join(",", parts));
                }
                PrintWriter inventoryWriter = new PrintWriter(new FileWriter(inventoryFile));
                for (String line : updatedInventory) {
                    inventoryWriter.println(line);
                }
                inventoryWriter.close();

                // 5. Log purchase in purchaseHistory.txt
                PrintWriter historyWriter = new PrintWriter(new FileWriter(purchaseHistoryFile, true));
                for (CartItem item : cart.getItems()) {
                    historyWriter.printf("%s,%s,%d,$%.2f,%s\n",
                            customerID, item.productID, item.quantity, item.price * item.quantity, new Date());
                }
                historyWriter.close();
            } else {
                System.out.println("Purchase canceled.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Inventory file not found.");
        } catch (IOException e) {
            System.out.println("Error: Could not write to file.");
        }
    }
*/

    
     
    
} 

    

