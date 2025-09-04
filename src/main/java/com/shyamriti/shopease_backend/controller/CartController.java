package com.shyamriti.shopease_backend.controller;

import com.shyamriti.shopease_backend.model.CartModel;
import com.shyamriti.shopease_backend.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<CartModel> addToCart(
            Authentication authentication,
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") int quantity) {
        String email = authentication.getName();
        return ResponseEntity.ok(cartService.addToCart(email, productId, quantity));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFromCart(
            Authentication authentication,
            @RequestParam Long productId) {
        String email = authentication.getName();
        cartService.removeFromCart(email, productId);
        return ResponseEntity.ok("Product removed from cart");
    }

    @GetMapping("/view")
    public ResponseEntity<List<CartModel>> viewCart(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(cartService.viewCart(email));
    }
}
