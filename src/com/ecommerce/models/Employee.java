package com.ecommerce.models;

public class Employee extends User {
    public Employee(String name, String email, String password) {
        super(name, email, password, "Employee");
    }
}
