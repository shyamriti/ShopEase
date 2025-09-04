package com.shyamriti.shopease_backend.service;

import com.shyamriti.shopease_backend.model.CartModel;
import com.shyamriti.shopease_backend.model.ProductModel;
import com.shyamriti.shopease_backend.model.UserModel;
import com.shyamriti.shopease_backend.repository.CartRepository;
import com.shyamriti.shopease_backend.repository.ProductRepository;
import com.shyamriti.shopease_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public CartModel addToCart(String email, Long productId, int quantity) {
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ProductModel product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return cartRepository.findByUserAndProductId(user, productId)
                .map(cartItem -> {
                    cartItem.setQuantity(cartItem.getQuantity() + quantity);
                    return cartRepository.save(cartItem);
                })
                .orElseGet(() -> cartRepository.save(new CartModel(null, user, product, quantity)));
    }

    public void removeFromCart(String email, Long productId) {
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        cartRepository.deleteByUserAndProductId(user, productId);
    }

    public List<CartModel> viewCart(String email) {
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepository.findByUser(user);
    }
}
