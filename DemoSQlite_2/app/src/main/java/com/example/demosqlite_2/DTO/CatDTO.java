package com.example.demosqlite_2.DTO;

public class CatDTO {
    int id;
    String name;

    public String toString(){
        return "ID = " + id + ",name = " + name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
