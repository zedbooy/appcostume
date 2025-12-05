package com.example.costumerental.model;

/**
 * Model class representing a Costume
 * This class holds all the data for a single costume item
 */
public class CostumeModel {
    private Long id;
    private String name;
    private String description;
    private double price;
    private String size;
    private String imageUrl;
    private boolean available;

    // Default constructor
    public CostumeModel() {
    }

    // Constructor with all fields
    public CostumeModel(Long id, String name, String description, double price, 
                       String size, String imageUrl, boolean available) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.size = size;
        this.imageUrl = imageUrl;
        this.available = available;
    }

    // Constructor without ID (for creating new costumes)
    public CostumeModel(String name, String description, double price, 
                       String size, String imageUrl, boolean available) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.size = size;
        this.imageUrl = imageUrl;
        this.available = available;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getSize() {
        return size;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "CostumeModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", available=" + available +
                '}';
    }
}
