package com.pluralsight;

public abstract class OrderItem {

    protected String name;

    public OrderItem(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public abstract double getPrice();
    public abstract String getSummary();
}
