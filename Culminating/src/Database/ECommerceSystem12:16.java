//Aarna, ICS3U, Dec 20
// Culminating Project - Ecommerce Database

package Database;
import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class ECommerceSystem12:16{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Welcome message
        System.out.println("Welcome to Neon! An E-Commerce System to buy your electronics.");
        
        logIn(scanner);  // Log in the user
		displayCatalogue();  // Display the product catalog after login
    }
    
    // login Method logic
    public static void logIn(Scanner scanner) {
        System.out.println("Are you a Customer? (Enter 'Yes' or 'No')");
        String userType = scanner.nextLine();

        if (userType.equalsIgnoreCase("Yes")) {
            System.out.println("Are you a new or returning customer? (Enter 'New' or 'Returning')");
            String customerType = scanner.nextLine();

            if (customerType.equalsIgnoreCase("New")) {
                newCustomer(scanner); // Call newCustomer method 
            } 
            else if (customerType.equalsIgnoreCase("Returning")) {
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
    
   
    public static void displayCatalogue() {
        try {
            File file = new File("catalogue.txt");
            Scanner fileScanner = new Scanner(file);

            System.out.println("--- Product Catalogue ---");

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: catalogue.txt file not found.");
        }
    }
    // Add to cart method
    public static void addToCart(Scanner scanner) {
    	ArrayList<String> cart = new ArrayList<>();
    	// Show catalog to the user
        displayCatalogue();
        
        System.out.println("How many items would you like to add to your cart?");
        int numItems = scanner.nextInt();  // Get number of items to add
        scanner.nextLine();  
        
     // Add to the cart
        for (int i = 0; i < numItems; i++) {
            System.out.println("Enter the product ID of the item you want to add to your cart:");
            String productId = scanner.nextLine();
            
            // validate product ID
            if (isValidProduct(productId)) {
                cart.add(productId);  // Add product to cart
                System.out.println("Item added to your cart.");
            } else {
                System.out.println("Invalid Product ID. Please try again.");
                i--;  
            }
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
} 

    

