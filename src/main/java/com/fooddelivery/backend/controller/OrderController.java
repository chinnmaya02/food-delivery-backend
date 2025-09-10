package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.entity.Order;
import com.fooddelivery.backend.entity.OrderItem;
import com.fooddelivery.backend.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create new order
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        Long restaurantId = Long.valueOf(body.get("restaurantId").toString());
        double userLat = Double.parseDouble(body.get("userLat").toString());
        double userLng = Double.parseDouble(body.get("userLng").toString());

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> itemsMap = (List<Map<String, Object>>) body.get("items");

        List<OrderItem> items = itemsMap.stream().map(m -> {
            OrderItem oi = new OrderItem();
            oi.setQuantity(Integer.parseInt(m.get("quantity").toString()));
            oi.setMenuItem(new com.fooddelivery.backend.entity.MenuItem());
            oi.getMenuItem().setId(Long.valueOf(m.get("menuItemId").toString()));
            return oi;
        }).toList();

        try {
            Order saved = orderService.createOrder(userId, restaurantId, items, userLat, userLng);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get user orders
    @GetMapping("/user/{userId}")
    public List<Order> userOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }

    // Admin: view all bookings
    @GetMapping("/all")
    public List<Order> allOrders() {
        return orderService.getAllOrders();
    }
}
