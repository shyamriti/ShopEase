package com.shyamriti.shopease_backend.repository;

import com.shyamriti.shopease_backend.model.OrderModel;
import com.shyamriti.shopease_backend.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {
    List<OrderModel> findByUser(UserModel user);
}
