package com.example.orderservice.service;

import com.example.orderservice.client.ProductClient;
import com.example.orderservice.client.UserClient;
import com.example.orderservice.dto.ProductDto;
import com.example.orderservice.dto.UserDto;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order create(Order order) {
        // простая бизнес-логика вычисляем общую стоимость
        order.setTotalPrice(order.getQuantity() * 100.0); // заглушка, пока нет ProductService связи
        return repository.save(order);
    }

    public Order update(Long id, Order newOrder) {
        Order order = getById(id);
        order.setUserId(newOrder.getUserId());
        order.setProductId(newOrder.getProductId());
        order.setQuantity(newOrder.getQuantity());
        order.setTotalPrice(newOrder.getTotalPrice());
        return repository.save(order);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
