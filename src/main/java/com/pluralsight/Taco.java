package com.pluralsight;

import java.util.ArrayList;

public class Taco extends OrderItem{

    private String size;
    private String shellType;
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;
    private boolean coveredInSalsaAndQueso;

    public Taco(String size, String shellType){
        super("Taco");
        this.size = size;
        this.shellType = shellType;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
        this.coveredInSalsaAndQueso = false;

        if (size.equalsIgnoreCase("Burrito")){
            addIncludedBurritoToppings();
        }
    }

    public void addIncludedBurritoToppings(){
        toppings.add(new Topping("rice","regular",false));
        toppings.add(new Topping("Beans","regula",false));
        toppings.add(new Topping("cheese","regular",false));
    }
    public void addTopping(Topping topping){
        toppings.add(topping);
    }
    public void addSauce(String sauce){
        sauces.add(sauce);
    }
    public void addSide(String side){
        sides.add(side);
    }
    public void setCoveredInSalsaAndQueso(boolean covered){
        this.coveredInSalsaAndQueso = covered;
    }

    private double getShellPrice(){
        switch (size.toLowerCase()){
            case "single" :
                return 3.50;
            case"3-taco":
                return 5.00;
            default:
                return 8.50;
        }
    }
    @Override
    public double getPrice(){
        double total = getShellPrice();

        for (Topping topping : toppings){
            total = total + topping.getPrice(size);
        }
        return total;
    }
    @Override
    public String getSummary(){
        String price = String.format("%.2f", getPrice());

        String titleLine = "Taco - " + size + ", " + shellType + " - $" + price; String toppingLine = "   Toppings: " + getToppingNames();
        String sauceLine   = "   Sauces: " + String.join(", ", sauces);
        String sideLine    = "   Sides: " + String.join(", ", sides);

        String summary = titleLine + "\n" + toppingLine + "\n" + sauceLine + "\n" + sideLine + "\n";

        if (coveredInSalsaAndQueso) {
            summary = summary + "   Covered in salsa and queso\n";
        }

        return summary;
    }

    // Turns the toppings into text like: "carnitas, extra carnitas, cheddar"
    private String getToppingNames() {
        ArrayList<String> names = new ArrayList<>();

        for (Topping topping : toppings) {
            if (topping.isExtra()) {
                names.add("extra " + topping.getName());
            } else {
                names.add(topping.getName());
            }
        }

        return String.join(", ", names);
    }
}