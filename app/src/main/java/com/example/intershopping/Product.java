package com.example.intershopping;

import java.io.Serializable;

public class Product implements Serializable {
    private final int id;
    private final String name;
    private final double price;
    private final int stock;
    private final String category;

    public Product(int id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }
}
