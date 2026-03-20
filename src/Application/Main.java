package Application;

import Entities.Product;

import java.util.Scanner;

import static Entities.Product.quantity;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product product = new Product();

        System.out.println("Enter product data : ");
        System.out.print("Product name: ");
        Product.name = sc.nextLine();
        System.out.print("Product price: ");
        Product.price = sc.nextDouble();
        System.out.print("Quantity in stock: ");
        quantity = sc.nextInt();

        System.out.println("Quantity product data : " + product);

        System.out.println();
        System.out.println("Enter updated product data : ");
        int quantity = sc.nextInt();
        product.addProduct(quantity);

        System.out.println();
        System.out.println("Updated product data : " + product);



        System.out.println();
        System.out.println("Product removed from stock : ");
        quantity = sc.nextInt();
        product.removeProduct(quantity);

        System.out.println();
        System.out.println("Update data : " + product);


        sc.close();
    }

}
