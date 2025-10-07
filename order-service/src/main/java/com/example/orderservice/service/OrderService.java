package com.example.orderservice.service;

import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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
