package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.entity.MenuItem;
import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.repo.MenuItemRepository;
import com.fooddelivery.backend.repo.RestaurantRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantRepository restaurantRepo;
    private final MenuItemRepository menuItemRepo;

    public RestaurantController(RestaurantRepository restaurantRepo, MenuItemRepository menuItemRepo) {
        this.restaurantRepo = restaurantRepo;
        this.menuItemRepo = menuItemRepo;
    }

    // Get all restaurants
    @GetMapping
    public List<Restaurant> allRestaurants() {
        return restaurantRepo.findAll();
    }

    // Get one restaurant
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable Long id) {
        return restaurantRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create restaurant (admin only later)
    @PostMapping
    public Restaurant createRestaurant(@Valid @RequestBody Restaurant restaurant) {
        return restaurantRepo.save(restaurant);
    }

    // Add menu item to restaurant
    @PostMapping("/{id}/menu")
    public ResponseEntity<MenuItem> addMenuItem(@PathVariable Long id, @Valid @RequestBody MenuItem item) {
        return restaurantRepo.findById(id).map(r -> {
            item.setRestaurant(r);
            return ResponseEntity.ok(menuItemRepo.save(item));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Get menu items
    @GetMapping("/{id}/menu")
    public ResponseEntity<List<MenuItem>> getMenu(@PathVariable Long id) {
        return restaurantRepo.findById(id)
                .map(r -> ResponseEntity.ok(r.getMenuItems()))
                .orElse(ResponseEntity.notFound().build());
    }
}
