package com.restaurant.service;

import com.restaurant.model.MenuItem;
import com.restaurant.repository.MenuRepository;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class MenuService {
    private final MenuRepository repo;

    public MenuService(MenuRepository repo) throws IOException {
        this.repo = repo;
        Map<String, MenuItem> menu = readMenu();

        for (MenuItem old : repo.findAll()) {
            MenuItem wanted = menu.remove(old.getName());
            if (wanted == null) {
                repo.delete(old);
            } else {
                old.setCategory(wanted.getCategory());
                old.setPrice(wanted.getPrice());
                old.setImage(wanted.getImage());
                old.setDescription(wanted.getDescription());
                repo.save(old);
            }
        }
        repo.saveAll(menu.values());
    }

    private Map<String, MenuItem> readMenu() throws IOException {
        String text = new ClassPathResource("menu.txt")
            .getContentAsString(StandardCharsets.UTF_8);
        Map<String, MenuItem> menu = new LinkedHashMap<>();

        for (String line : text.split("\\R")) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] p = line.split("\\|", -1);
            if (p.length != 5)
                throw new IllegalStateException("Bad line in menu.txt: " + line);
            MenuItem item = new MenuItem(p[0].trim(), p[1].trim(),
                Double.parseDouble(p[2].trim()));
            item.setImage(p[3].trim());
            item.setDescription(p[4].trim());
            menu.put(item.getName(), item);
        }
        return menu;
    }

    public List<MenuItem> getAllItems() {
        return repo.findAll(Sort.by("id"));
    }
}