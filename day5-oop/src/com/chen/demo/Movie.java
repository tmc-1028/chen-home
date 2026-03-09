package com.chen.demo;

public class Movie {
    private int id;
    private String name;
    private double price;
    private String actor;

    public Movie() {
    }
    //定义一个有参构造器
    public Movie(int id, String name, double price, String actor) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.actor = actor;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public void setActor(String actor) {
        this.actor = actor;
    }
    public String getActor() {
        return actor;
    }






}
