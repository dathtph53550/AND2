package com.example.test3;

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

}
