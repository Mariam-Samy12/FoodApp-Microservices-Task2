package com.example.food.order.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Component
public class MenuClient {

    private final RestTemplate restTemplate;
    private final String menuServiceUrl;

    public MenuClient(
            RestTemplate restTemplate,
            @Value("${menu.service.url}") String menuServiceUrl) {
        this.restTemplate = restTemplate;
        this.menuServiceUrl = menuServiceUrl;
    }

    public boolean itemExists(String item) {
        URI uri = UriComponentsBuilder
                .fromHttpUrl(menuServiceUrl)
                .path("/menu/exists")
                .queryParam("item", item)
                .encode()
                .build()
                .toUri();

        Boolean result = restTemplate.getForObject(uri, Boolean.class);
        return Boolean.TRUE.equals(result);
    }

    public Double getPrice(String item) {
        URI uri = UriComponentsBuilder
                .fromHttpUrl(menuServiceUrl)
                .path("/menu/price")
                .queryParam("item", item)
                .encode()
                .build()
                .toUri();

        return restTemplate.getForObject(uri, Double.class);
    }
}
