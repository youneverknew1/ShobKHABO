package com.restaurant.model;

import jakarta.persistence.*;

@Entity
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String category;
    private double price;
    private boolean available;
    private String image;
    private String description;

    protected MenuItem() {}

    public MenuItem(int id, String name, String category, double price) {
        this.id = id;
        setName(name);
        setCategory(category);
        setPrice(price);
        this.available = true;
    }

    public MenuItem(String name, String category, double price) {
        this(0, name, category, price);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public String getImage() { return image; }
    public String getDescription() { return description; }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        this.name = name;
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank())
            throw new IllegalArgumentException("Category is required");
        this.category = category;
    }

    public void setPrice(double price) {
        if (price <= 0)
            throw new IllegalArgumentException("Price must be positive");
        this.price = price;
    }

    public void setAvailable(boolean available) { this.available = available; }
    public void setImage(String image) { this.image = image; }
    public void setDescription(String description) { this.description = description; }

    public void displayItem() {
        System.out.println(id + " | " + name + " | " + category + " | " + price);
    }
}