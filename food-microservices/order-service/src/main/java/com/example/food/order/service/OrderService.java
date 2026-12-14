package com.example.food.order.service;

import com.example.food.order.client.MenuClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class OrderService {

    private final MenuClient menuClient;
    private final List<String> orders = new CopyOnWriteArrayList<>();

    public OrderService(MenuClient menuClient) {
        this.menuClient = menuClient;
    }

    public String placeOrder(String customer, String item) {
        if (!menuClient.itemExists(item)) {
            return "Error: not on the menu";
        }

        Double price = menuClient.getPrice(item);
        if (price == null) {
            return "Error: price is unavailable";
        }

        orders.add(customer + ":" + item);
        return "Order for " + item + " costs " + price + " EGP";
    }

    public List<String> getOrders() {
        return List.copyOf(orders);
    }
}
