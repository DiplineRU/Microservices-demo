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
    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;

    @CircuitBreaker(name = "orderCB", fallbackMethod = "fallbackCreate")
    public Order createOrder(Long userId, Map<Long,Integer> productMap) {
        // validate user
        UserDto user = userClient.getUser(userId);
        if (user == null) {
            throw new EntityNotFoundException("User not found: " + userId);
        }

        Order order = new Order();
        order.setUserId(userId);

        List<OrderItem> items = new ArrayList<>();
        for (var entry : productMap.entrySet()) {
            ProductDto p = productClient.getProduct(entry.getKey());
            if (p == null) {
                throw new EntityNotFoundException("Product not found: " + entry.getKey());
            }
            OrderItem item = new OrderItem();
            item.setProductId(p.getId());
            item.setQuantity(entry.getValue());
            item.setOrder(order);
            items.add(item);
        }
        order.setItems(items);
        return orderRepository.save(order);
    }

    public Order fallbackCreate(Long userId, Map<Long,Integer> productMap, Throwable t) {
        throw new IllegalStateException("Order creation failed - downstream service unavailable", t);
    }

    public List<Order> findByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Order not found: " + id));
    }
}
