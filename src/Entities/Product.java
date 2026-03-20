package Entities;

public class Product {

    public static String name;
    public static double price;
    public static int quantity;

    public double totalValueInStock() {
        return price * quantity;
    }
    public void addProduct( int quantity) {
        this.quantity += quantity;
    }
    public void removeProduct( int quantity) {
        this.quantity -= quantity;
    }

    public String toString() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }

}
