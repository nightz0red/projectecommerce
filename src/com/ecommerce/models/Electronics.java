package com.ecommerce.models;

public class Electronics extends Product {
    private String brand;
    private String model;

    public Electronics(int id, String name, double price, int stockQuantity, String brand, String model) {
        super(id, name, price, stockQuantity);
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void displayInfo() {
        System.out.println("Electronics: " + brand + " " + model + " - " + getName() + ", $" + getPrice());
    }
}
