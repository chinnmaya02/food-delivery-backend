package com.fooddelivery.backend.service;

import com.fooddelivery.backend.entity.*;
import com.fooddelivery.backend.repo.*;
import com.fooddelivery.backend.util.DistanceUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final RestaurantRepository restaurantRepo;
    private final MenuItemRepository menuRepo;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo,
                        RestaurantRepository restaurantRepo, MenuItemRepository menuRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.restaurantRepo = restaurantRepo;
        this.menuRepo = menuRepo;
    }

    public Order createOrder(Long userId, Long restaurantId, List<OrderItem> items,
                             double userLat, double userLng) {
        User user = userRepo.findById(userId).orElseThrow();
        Restaurant restaurant = restaurantRepo.findById(restaurantId).orElseThrow();

        // distance check
        double dist = DistanceUtil.distance(userLat, userLng,
                restaurant.getLatitude(), restaurant.getLongitude());
        if (dist > 100) {
            throw new IllegalArgumentException("Delivery outside 100 km range");
        }

        Order order = new Order();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setUserLat(userLat);
        order.setUserLng(userLng);

        double subtotal = 0;
        for (OrderItem oi : items) {
            MenuItem mi = menuRepo.findById(oi.getMenuItem().getId()).orElseThrow();
            oi.setMenuItem(mi);
            oi.setPrice(mi.getPrice());
            oi.setLineTotal(oi.getPrice() * oi.getQuantity());
            oi.setOrder(order);
            subtotal += oi.getLineTotal();
            order.getItems().add(oi);
        }

        double gst = subtotal * 0.18;
        double total = subtotal + gst;

        order.setSubtotal(subtotal);
        order.setGst(gst);
        order.setTotal(total);

        return orderRepo.save(order);
    }

    public List<Order> getUserOrders(Long userId) {
        User user = userRepo.findById(userId).orElseThrow();
        return orderRepo.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
}
