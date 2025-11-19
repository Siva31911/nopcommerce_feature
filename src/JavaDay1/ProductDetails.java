package JavaDay1;

public class ProductDetails {
	public static void main(String[] args) {

        // Product details assigning value
        int productID = 111;
        String productName = "Laptop";
        double price = 49999.75;
        int quantity = 2;
        boolean available = true;

        // Calculating the bill
        double totalBill = price * quantity;

        // Displaying all product details with total bill of two laptops
        System.out.println("Product Details:");
        System.out.println("Product ID: " + productID);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Available: " + available);
        System.out.println("Total Bill: " + totalBill);
    }

	
}
