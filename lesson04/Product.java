public class Product {
    public static void main(String[] args) {
        String productName = "Pizza";
        double price = 19.90;
        int quantity = 5;
        boolean isInStock = true;

        System.out.println("Name of product: " + productName);
        System.out.println("Price of product: " + price);
        System.out.println("product quantity: " + quantity);
        System.out.println("In stock: " + isInStock);

        price = 10.99;
        quantity = 10;
        System.out.println("Price of product: " + price);
        System.out.println("product quantity: " + quantity);

    }
}