/*
 * COM1321 Assignment 1
 * Student Number: 26005636
 *
 * Complete the methods marked TODO using your own implementation.
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Products {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<ReportData> productList = new ArrayList<>();

    public void DisplayMenu() {
        // TODO:
        // Display the application menu and process the user's selection.
        //
        // Required options:
        // 1. Capture a new product
        // 2. Search for a product
        // 3. Update a product
        // 4. Delete a product
        // 5. Print report
        // 6. Exit application
    }

    public void CaptureProduct() {
        // TODO:
        // Ask the user for:
        // - Product code
        // - Product name
        // - Product category (1-5)
        // - Warranty (1 = 6 months, anything else = 2 years)
        // - Price
        // - Stock level
        // - Supplier
        //
        // Validate the category and save the completed product.
    }

    public void SaveProduct() {
        // TODO:
        // Add the captured product to productList.
    }

    public void SearchProduct() {
        // TODO:
        // Ask for a product code, search productList,
        // and display the product if found.
    }

    public void UpdateProduct() {
        // TODO:
        // Find a product by product code.
        // Allow the user to update:
        // - warranty
        // - price
        // - stock level
    }

    public void DeleteProduct() {
        // TODO:
        // Find a product by product code,
        // ask for confirmation, and remove it.
    }

    public void PrintReport() {
        // TODO:
        // Display all products and calculate:
        // - Total product count
        // - Total product value
        // - Average product value
    }

    public void ExitApplication() {
        // TODO:
        // Close resources and terminate the application.
        scanner.close();
        System.exit(0);
    }
}
