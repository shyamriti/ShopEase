package com.shyamriti.shopease_backend.repository;

import com.shyamriti.shopease_backend.model.CartModel;
import com.shyamriti.shopease_backend.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartModel, Long> {
    List<CartModel> findByUser(UserModel user);

    Optional<CartModel> findByUserAndProductId(UserModel user, Long productId);

    void deleteByUserAndProductId(UserModel user, Long productId);
}
