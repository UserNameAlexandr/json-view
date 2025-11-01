package org.example.jsonview.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.jsonview.model.Order;
import org.example.jsonview.model.User;
import org.example.jsonview.service.OrderService;
import org.example.jsonview.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


import java.util.List;

import static org.mockito.Mockito.when;

@WebMvcTest (OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private static Order getOrder() {
        return new Order
        (1, "Телефон", 20000, "В пути");
    }

    @Test
    public void findAllOrdersTest() throws Exception {

        Order order = getOrder();
        when(orderService.findAll()).thenReturn(List.of(order));

       mockMvc.perform(get("/shop/orders"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.[0].orderId").value(1))
               .andExpect(jsonPath("$.[0].productName").value("Телефон"))
               .andExpect(jsonPath("$.[0].price").value(20000))
               .andExpect(jsonPath("$.[0].status").value("В пути"));
    }

    @Test
    public void findByIdTest() throws Exception {
        Order order = getOrder();
        when(orderService.findById(order.getOrderId())).thenReturn(order);

        mockMvc.perform(get("/shop/orders/" + order.getOrderId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1))
                .andExpect(jsonPath("$.productName").value("Телефон"))
                .andExpect(jsonPath("$.price").value(20000))
                .andExpect(jsonPath("$.status").value("В пути"));


    }

    @Test
    public void createOrderTest() throws Exception {
        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setUsername("Alex");

        when(userService.findById(1)).thenReturn(mockUser);
        Order savedOrder = new Order(1, "Телефон", 20000, "В пути");
        savedOrder.setUser(mockUser);
        when(orderService.save(any(Order.class))).thenReturn(savedOrder);

        mockMvc.perform(post("/shop/orders/new")
                        .param("userId", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(savedOrder)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.orderId").value(1))
                .andExpect(jsonPath("$.productName").value("Телефон"))
                .andExpect(jsonPath("$.price").value(20000))
                .andExpect(jsonPath("$.status").value("В пути"));
    }

    @Test
    public void deleteOrderTest() throws Exception {
        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setUsername("Alex");

        Order deleteOrder = new Order(1, "Телефон", 20000, "В пути");
        deleteOrder.setUser(mockUser);
        when(orderService.findById(1)).thenReturn(deleteOrder);

        doNothing().when(orderService).delete(deleteOrder.getOrderId());

        mockMvc.perform(delete("/shop/orders/1"))
                .andExpect(status().isOk());
    }





}
