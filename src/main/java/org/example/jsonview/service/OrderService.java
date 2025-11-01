package org.example.jsonview.service;

import org.example.jsonview.exeption.OrderNotFoundException;
import org.example.jsonview.model.Order;
import org.example.jsonview.repository.OrderRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    private OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }
    @Transactional
    public List<Order> findAll() {
        return orderRepo.findAll();
    }
    @Transactional
    public Order findById (int id) {
        if (orderRepo.findById(id).isPresent()) throw new OrderNotFoundException("Order not found");
        return orderRepo.findById(id).orElse(null);
    }
    @Transactional
    public Order save(Order order) {
        return orderRepo.save(order);
    }
    @Transactional
    public Order update(Order order) {
        Order existingOrder = orderRepo.findById(order.getOrderId()).orElse(null);
        if(existingOrder == null) throw new OrderNotFoundException("Order not found");
        if (!order.getProductName().isEmpty()) existingOrder.setProductName(order.getProductName());
        if (order.getPrice() != null) existingOrder.setPrice(order.getPrice());
        if (!order.getStatus().isEmpty()) existingOrder.setStatus(order.getStatus());
        return orderRepo.save(existingOrder);
    }

    @Transactional
    public void delete (int id) {
        if (orderRepo.findById(id).isEmpty()) throw new OrderNotFoundException("Order not found");
        orderRepo.deleteById(id);
    }
}
