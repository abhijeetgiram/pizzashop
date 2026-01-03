package com.abhijeetgiram.pizzashop.service;

import com.abhijeetgiram.pizzashop.dto.CreateOrderRequest;
import com.abhijeetgiram.pizzashop.model.Order;
import com.abhijeetgiram.pizzashop.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setItem(request.getItem());
        order.setQuantity(request.getQuantity());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
