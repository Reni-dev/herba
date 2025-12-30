package com.example.model;

public class Herba {
    public int id;
    public String name;

    //Constructors
    public Herba(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Herba(String name) {
        this.name = name;
    }

    public Herba() {
    }

    //Getters and Setters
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
