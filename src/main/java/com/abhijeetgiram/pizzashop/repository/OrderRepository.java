package com.abhijeetgiram.pizzashop.repository;

import com.abhijeetgiram.pizzashop.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
