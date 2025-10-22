package com.ecommerce.models;

public class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(int id, String name, double price, int stockQuantity, String size, String material) {
        super(id, name, price, stockQuantity);
        this.size = size;
        this.material = material;
    }

    @Override
    public void displayInfo() {
        System.out.println("Clothing: " + getName() + " (size: " + size + ", material: " + material + "), $" + getPrice());
    }
}
