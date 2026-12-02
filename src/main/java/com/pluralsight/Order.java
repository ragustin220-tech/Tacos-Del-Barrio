package com.pluralsight;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;
    private LocalDateTime orderDate;

    public Order() {
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public double getTotalPrice() {
        double total = 0;


        for (OrderItem item : items) {
            total = total + item.getPrice();
        }

        return total;
    }

    public boolean isValidOrder() {
        return items.size() > 0;
    }

    public String getOrderDetails() {
        String details = "";


        for (OrderItem item : items) {
            details = details + item.getSummary() + "\n";
        }

        String total = String.format("%.2f", getTotalPrice());
        details = details + "TOTAL: $" + total;

        return details;
    }
}
