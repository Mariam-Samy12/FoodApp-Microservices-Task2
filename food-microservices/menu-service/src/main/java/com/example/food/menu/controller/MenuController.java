package com.example.food.menu.controller;

import com.example.food.menu.service.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        return menuService.getPrice(item);
    }

    @GetMapping("/menu/exists")
    public boolean exists(@RequestParam String item) {
        return menuService.itemExists(item);
    }
}
