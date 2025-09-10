package com.fooddelivery.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private double price; // unit price
    private double lineTotal; // quantity * price

    @ManyToOne
    private MenuItem menuItem;

    @ManyToOne
    private Order order;
}
