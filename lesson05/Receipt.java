public class Receipt {
    public static void main(String[] args) {
        double price = 4.5;
        int quantity = 6;
        double payment = 50.0;
        double total = price * quantity;
        double change = payment - total;
        System.out.println("Price per item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("total: " + total);
        System.out.println("Change: " + change);
    }
}