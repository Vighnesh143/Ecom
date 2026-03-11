package com.example.Ecom.model;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String type; // "IT" or "Electrician"
    private String icon;
    private String color;
    private String price;

    public Service() {}
    public Service(String title, String description, String type, String icon, String color, String price) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.icon = icon;
        this.color = color;
        this.price = price;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }
}