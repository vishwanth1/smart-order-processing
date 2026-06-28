package com.example.smart_order_processing.repository;

import com.example.smart_order_processing.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
