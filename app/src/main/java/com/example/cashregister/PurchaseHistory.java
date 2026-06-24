package com.example.cashregister;
public class PurchaseHistory {
    private String productName;
    private int quantity;
    private double totalPrice;
    private String purchaseDate;
    public PurchaseHistory(String productName, int quantity, double totalPrice, String purchaseDate) {
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.purchaseDate = purchaseDate;
    }
    public String getProductName() {
        return productName;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public String getPurchaseDate() {
        return purchaseDate;
    }
}
