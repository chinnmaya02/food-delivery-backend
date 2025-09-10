package com.fooddelivery.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // user who placed order
    @ManyToOne
    private User user;

    // restaurant
    @ManyToOne
    private Restaurant restaurant;

    // order items
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();


    private double userLat;
    private double userLng;
    // amount after GST

    private double subtotal;
    private double gst;
    private double total;


}
