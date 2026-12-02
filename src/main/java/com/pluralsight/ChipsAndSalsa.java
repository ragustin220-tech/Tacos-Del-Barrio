package com.pluralsight;

public class ChipsAndSalsa extends OrderItem{
    private String salsaType;

    public ChipsAndSalsa(String salsaType){
        super("Chips & Salsa");
        this.salsaType = salsaType;
    }
    @Override
    public double getPrice(){
        return 1.50;
    }
    @Override
    public String getSummary(){
        return name + " (" + salsaType + ") - $" + String.format("%.2f", getPrice());
    }
}
