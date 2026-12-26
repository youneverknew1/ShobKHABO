package com.restaurant.service;

import com.restaurant.model.MenuItem;
import com.restaurant.repository.MenuRepository;
import java.util.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class MenuService {
    private final MenuRepository repo;
    private final Map<String, MenuItem> menu = new LinkedHashMap<>();

    public MenuService(MenuRepository repo) {
        this.repo = repo;

        // Format "Name:Price". Edit here, then restart
        add("Starters", "Samosa:20", "Spring Rolls:120", "Chicken Wings:250",
            "French Fries:120", "Momos:180", "Fuchka:60", "Nachos:220", "Garlic Bread:150");

        add("Rice & Mains", "Kacchi Biryani:350", "Chicken Biryani:220", "Beef Biryani:280",
            "Fried Rice:220", "Grilled Chicken:320", "Steak:650", "Burger:250",
            "Pizza:450", "Pasta:280", "Noodles:200");

        add("Breads & Sides", "Laccha Paratha:40", "Luchi:15", "Naan:40", "Roti:15",
            "Salad:100", "Coleslaw:90", "Mashed Potatoes:120", "Raita:60");

        add("Curries & Platters", "Butter Chicken:320", "Fish Curry:250", "Beef Curry:300",
            "Dal:60", "Vegetable Platter:220", "Seekh Kabab:180", "Boti Kabab:220");

        add("Desserts", "Rasmalai:80", "Gulab Jamun:40", "Mishti Doi:60",
            "Brownie:150", "Cheesecake:250", "Ice Cream:100");

        add("Hot Drinks", "Milk Tea:30", "Masala Chai:40", "Black Tea:20", "Green Tea:30",
            "Espresso:120", "Latte:180", "Cappuccino:180", "Hot Chocolate:160");

        add("Cold Drinks", "Cold Coffee:160", "Iced Tea:100", "Milkshake:180",
            "Smoothie:200", "Mocktail:180");

        add("Traditional & Fruit", "Sweet Lacchi:90", "Salted Lacchi:80",
            "Fresh Lime Soda:80", "Sherbet:60", "Fruit Juice:120");

        add("Soft Drinks", "Cola:40", "Lemon Lime Soda:40", "Sparkling Water:80");

        save();
    }

    private void add(String category, String... entries) {
        for (String entry : entries) {
            String[] part = entry.split(":");
            menu.put(part[0], new MenuItem(part[0], category, Double.parseDouble(part[1])));
        }
    }

    // Updates existing food, adds new food, removes food not listed above
    private void save() {
        for (MenuItem old : repo.findAll()) {
            MenuItem wanted = menu.remove(old.getName());
            if (wanted == null) {
                repo.delete(old);
            } else {
                old.setCategory(wanted.getCategory());
                old.setPrice(wanted.getPrice());
                repo.save(old);
            }
        }
        repo.saveAll(menu.values());
    }

    public List<MenuItem> getAllItems() {
        return repo.findAll(Sort.by("id"));
    }
}