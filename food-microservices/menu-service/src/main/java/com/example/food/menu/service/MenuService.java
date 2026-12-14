package com.example.food.menu.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MenuService {

    private final Map<String, Double> menuPrices = Map.of(
            "pizza", 120.0,
            "burger", 90.0
    );

    public Double getPrice(String item) {
        return menuPrices.get(item);
    }

    public boolean itemExists(String item) {
        return menuPrices.containsKey(item);
    }
}
