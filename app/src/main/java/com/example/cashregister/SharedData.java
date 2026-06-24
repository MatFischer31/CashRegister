package com.example.cashregister;
import java.util.ArrayList;
public class SharedData {
    public static ArrayList<Product> products = new ArrayList<>();
    public static ArrayList<PurchaseHistory> history = new ArrayList<>();
    public static void initializeProducts() {
        if (products.isEmpty()) {
            products.add(new Product("Pante", 20.44, 10));
            products.add(new Product("Shoes", 10.44, 100));
            products.add(new Product("Hats", 5.90, 30));
            products.add(new Product("T-Shirts", 12.99, 25));
            products.add(new Product("Jackets", 45.50, 15));
        }
    }
}
