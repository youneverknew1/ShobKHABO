package com.restaurant;

import com.restaurant.model.MenuItem;

public class MenuTest {
    public static void main(String[] args) {
        MenuItem burger = new MenuItem(1, "Burger", "Food", 250);
        MenuItem coffee = new MenuItem(2, "Coffee", "Drink", 120);

        burger.displayItem();
        System.out.println("---------------");
        coffee.displayItem();

        try {
            burger.setPrice(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}