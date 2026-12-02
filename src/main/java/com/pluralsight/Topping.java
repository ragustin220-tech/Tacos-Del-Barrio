package com.pluralsight;

public class Topping {

 private String name;
 private String category;
 private boolean isExtra;

 public Topping(String name, String category, boolean isExtra){
     this.name = name;
     this.category = category;
     this.isExtra = isExtra;
 }
 public String getName(){
     return name;
 }
 public boolean isExtra(){
     return isExtra;
 }
 public double getPrice(String tacoSize){
     if (category.equalsIgnoreCase("meat")){
         if (isExtra){
             return priceForSize(tacoSize, 0.50, 1.00, 1.50);
         }
         return priceForSize(tacoSize, 1.00, 2.00, 3.00);
     }
     if (category.equalsIgnoreCase("cheese")){
         if (isExtra) {
             return priceForSize(tacoSize, 0.30, 0.60, 0.90);
         }
         return priceForSize(tacoSize, 0.75, 1.50, 2.25);
     }
     return 0;
 }

 private double priceForSize(String tacoSize, double single, double threeTaco, double burrito){
     switch (tacoSize.toLowerCase()){
         case "single":
             return single;
         case"3-taco":
             return threeTaco;
         default:
             return burrito;
     }
 }
}
