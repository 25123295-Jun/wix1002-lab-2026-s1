import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

public class L7Q6 {
    public static void main(String[] args) {
        HashMap<String, String> productNames = new HashMap<>();
        HashMap<String, Double> productPrices = new HashMap<>();

        // Read product.txt (ProductID,ProductName,ProductPrice)
        try (Scanner prodIn = new Scanner(new FileInputStream("product.txt"))) {
            while (prodIn.hasNextLine()) {
                String line = prodIn.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                productNames.put(parts[0].trim(), parts[1].trim());
                productPrices.put(parts[0].trim(), Double.parseDouble(parts[2].trim()));
            }
        } catch (IOException e) {
            System.out.println("Error reading product.txt: " + e.getMessage());
        }

        // Read order.txt (OrderID,ProductID,OrderQuantity) and display merged output
        System.out.printf("%-12s %-22s %-10s %-14s %-10s%n",
                "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");

        try (Scanner orderIn = new Scanner(new FileInputStream("order.txt"))) {
            while (orderIn.hasNextLine()) {
                String line = orderIn.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                String productId = parts[1].trim();
                int quantity = Integer.parseInt(parts[2].trim());

                String name = productNames.getOrDefault(productId, "Unknown");
                double price = productPrices.getOrDefault(productId, 0.0);
                double total = quantity * price;

                System.out.printf("%-12s %-22s %-10d %-14.2f %-10.2f%n",
                        productId, name, quantity, price, total);
            }
        } catch (IOException e) {
            System.out.println("Error reading order.txt: " + e.getMessage());
        }
    }
}
