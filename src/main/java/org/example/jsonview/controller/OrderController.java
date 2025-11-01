package org.example.jsonview.controller;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.Valid;
import org.example.jsonview.model.Order;
import org.example.jsonview.model.User;
import org.example.jsonview.model.Views;
import org.example.jsonview.service.OrderService;
import org.example.jsonview.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop/orders")
public class OrderController {

    private final OrderService orderService;

    private final UserService userService;
    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    @GetMapping()
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<List<Order>> getOrder() {
        List<Order> orders = orderService.findAll();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<Order> getOrderById (@PathVariable int id) {
        Order order = orderService.findById(id);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/new")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<Order> createOrder (@Valid @RequestBody Order order, @RequestParam int userId) {
        User user = userService.findById(userId);
        order.setUser(user);
        Order newOrder = orderService.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }

    @PutMapping("/{id}/edit")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<Order> updateOrder (@PathVariable int id, @Valid @RequestBody Order order) {
        order.setOrderId(id);
        return ResponseEntity.ok(orderService.update(order));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteOrder (@PathVariable int id) {;
        orderService.delete(id);
        return ResponseEntity.ok().build();
    }

}
