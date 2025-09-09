package com.example.demofirebase;

import androidx.annotation.NonNull;

public class Book {
    public String name;
    public int price;
    public String author;


    @NonNull
    @Override
    public String toString() {
        return "Name: " + name + "/Price: " + price + "/Author: " + author;
    }

    public Book() {
    }

    public Book(String name, int price, String author) {
        this.name = name;
        this.price = price;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
