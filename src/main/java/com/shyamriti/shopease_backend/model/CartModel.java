package com.shyamriti.shopease_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cart_items")
@Data
public class CartModel {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserModel user;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private ProductModel product;

    private int quantity;

    public CartModel(Long id, UserModel user, ProductModel product, int quantity) {
    this.id = id;
    this.user = user;
    this.product = product;
    this.quantity = quantity;
}

public CartModel() {}
}
