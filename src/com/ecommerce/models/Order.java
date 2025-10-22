package com.ecommerce.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private static int orderCounter = 1;
    private int orderId;
    private Customer customer;
    private List<OrderItem> items;
    private double totalAmount;
    private Date date;

    public Order(Customer customer) {
        this.orderId = orderCounter++;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.date = new Date();
    }

    public void addItem(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
        product.decreaseStock(quantity);
        calculateTotal();
    }

    public void calculateTotal() {
        totalAmount = 0;
        for (OrderItem item : items) {
            totalAmount += item.getLineTotal();
        }
    }

    public void printReceipt() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Date: " + date);
        for (OrderItem item : items) {
            System.out.println(item.getProduct().getName() + " x" + item.getQuantity() + " = $" + item.getLineTotal());
        }
        System.out.println("Total: $" + totalAmount + "\n");
    }
}
