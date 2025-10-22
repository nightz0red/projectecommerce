package com.ecommerce.app;

import com.ecommerce.models.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECommerceSystem {
    private List<User> users = new ArrayList<>();
    private List<Product> products = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public ECommerceSystem() {
        // начальные данные
        users.add(new Employee("Eve", "eve@shop.com", "1234"));
        products.add(new Book(1, "Java Programming", 40.0, 10, "James Gosling", "ISBN12345"));
        products.add(new Electronics(2, "Laptop", 800.0, 5, "HP", "Pavilion 15"));
        products.add(new Clothing(3, "T-shirt", 15.0, 20, "L", "Cotton"));
    }

    public void start() {
        while (true) {
            System.out.println("\n=== E-Commerce System ===");
            System.out.println("1. Customer Menu");
            System.out.println("2. Employee Menu");
            System.out.println("3. List Products");
            System.out.println("4. List Users");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> employeeMenu();
                case 3 -> listProducts();
                case 4 -> listUsers();
                case 0 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void customerMenu() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        Customer customer = new Customer(name, email, "pass");
        users.add(customer);

        Order order = new Order(customer);
        listProducts();
        System.out.print("Enter product ID to buy: ");
        int pid = scanner.nextInt();
        System.out.print("Enter quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();

        for (Product p : products) {
            if (p.getId() == pid && qty <= p.getStockQuantity()) {
                order.addItem(p, qty);
                orders.add(order);
                order.printReceipt();
                return;
            }
        }
        System.out.println("Invalid product or quantity.");
    }

    private void employeeMenu() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        for (User u : users) {
            if (u.getEmail().equals(email) && u instanceof Employee) {
                System.out.println("Employee logged in: " + u.getName());
                System.out.println("1. Add Product  2. View Orders");
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) addProduct();
                else if (choice == 2) listOrders();
                return;
            }
        }
        System.out.println("Access denied.");
    }

    private void addProduct() {
        System.out.print("Enter type (1-Book, 2-Electronics, 3-Clothing): ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        int id = products.size() + 1;
        switch (type) {
            case 1 -> {
                System.out.print("Author: "); String author = scanner.nextLine();
                System.out.print("ISBN: "); String isbn = scanner.nextLine();
                products.add(new Book(id, name, price, stock, author, isbn));
            }
            case 2 -> {
                System.out.print("Brand: "); String brand = scanner.nextLine();
                System.out.print("Model: "); String model = scanner.nextLine();
                products.add(new Electronics(id, name, price, stock, brand, model));
            }
            case 3 -> {
                System.out.print("Size: "); String size = scanner.nextLine();
                System.out.print("Material: "); String material = scanner.nextLine();
                products.add(new Clothing(id, name, price, stock, size, material));
            }
            default -> System.out.println("Invalid type.");
        }
        System.out.println("Product added.");
    }

    private void listProducts() {
        System.out.println("\n--- Product List ---");
        for (Product p : products) p.displayInfo();
    }

    private void listUsers() {
        System.out.println("\n--- User List ---");
        for (User u : users) u.displayInfo();
    }

    private void listOrders() {
        System.out.println("\n--- All Orders ---");
        for (Order o : orders) o.printReceipt();
    }
}
