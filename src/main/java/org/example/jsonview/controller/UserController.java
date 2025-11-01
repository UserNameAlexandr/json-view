package org.example.jsonview.controller;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.Valid;
import org.example.jsonview.model.User;
import org.example.jsonview.model.Views;
import org.example.jsonview.service.OrderService;
import org.example.jsonview.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop/users")
public class UserController {

    private OrderService orderService;

    private final UserService userService;

    public UserController(UserService userService, OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    @GetMapping()
    @JsonView(Views.UserSummary.class)
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<User> getUserById (@PathVariable int id) {
        User user = userService.findById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/new")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<User> createUser (@Valid @RequestBody User user) {
        User newUser = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<User> updateUser (@PathVariable int id,@Valid @RequestBody User user) {
        user.setId(id);
        return ResponseEntity.ok(userService.update(user));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteUser (@PathVariable int id) {
        userService.delete(id);
        return ResponseEntity.ok().build();
    }
}
