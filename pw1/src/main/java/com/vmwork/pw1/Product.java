package com.vmwork.pw1;

public class Product {
    private int id;
    private String title;
    private String description;
    private double price;
    private String category;
    private String imageUrl;
    private String location;

    public Product(int id, String title, String description, double price, String category, String imageUrl, String location) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getLocation() {
        return location;
    }

    public void setId(int id) {
        this.id = id;
    }
}
