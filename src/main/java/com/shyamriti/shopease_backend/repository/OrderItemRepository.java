package com.shyamriti.shopease_backend.repository;

import com.shyamriti.shopease_backend.model.OrderItemModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItemModel, Long> {
}
