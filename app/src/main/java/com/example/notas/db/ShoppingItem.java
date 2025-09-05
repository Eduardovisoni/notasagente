package com.example.notas.db;

public class ShoppingItem {
    private long id;
    private String productName;
    private boolean isPurchased;
    private String date;

    public ShoppingItem(long id, String productName, boolean isPurchased, String date) {
        this.id = id;
        this.productName = productName;
        this.isPurchased = isPurchased;
        this.date = date;
    }

    // Getters y Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public boolean isPurchased() { return isPurchased; }
    public void setPurchased(boolean purchased) { isPurchased = purchased; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
