package com.pluralsight;

public class Drink extends OrderItem {

    private String size;
    private String flavor;

    public Drink(String size, String flavor){
        super("com.pluralsight.Drink");
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double getPrice(){
      switch (size.toLowerCase()){
          case "small":
              return 2.00;
          case "medium":
              return 2.50;
          default:
              return 3.00;
      }
    }

    @Override
    public String getSummary(){
        return name + " (" + size + " " + flavor + ") - $" + String.format("%.2f",getPrice());
    }
}