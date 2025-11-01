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

import java.util.Arrays;
import java.util.List;


import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    private static User getUser() {
        User user = new User();
        user.setId(1);
        user.setUsername("Alex");
        user.setEmail("alex@gmail.com");
        user.setAddress("1234 SPB");
        user.setYearOfBirth(1998);
        user.setPhoneNumber("1234567890");

        Order order1 = new Order();
        order1.setOrderId(1);
        order1.setProductName("Laptop1");
        order1.setPrice(12000);
        order1.setStatus("выдан");
        order1.setUser(user);

        Order order2 = new Order();
        order2.setOrderId(2);
        order2.setProductName("Laptop2");
        order2.setPrice(22000);
        order2.setStatus("в пути");
        order2.setUser(user);

        user.setOrders(Arrays.asList(order1, order2));
        return user;
    }

    @Test
    public void testGetAllUsersSummaryView() throws Exception {
        User user = getUser();

        when(userService.findAll()).thenReturn(List.of(user));
        mockMvc.perform(get("/shop/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("Alex"))
                .andExpect(jsonPath("$[0].email").value("alex@gmail.com"))
                .andExpect(jsonPath("$[0].yearOfBirth").doesNotExist())
                .andExpect(jsonPath("$[0].address").doesNotExist())
                .andExpect(jsonPath("$[0].yearOfBirth").doesNotExist())
                .andExpect(jsonPath("$[0].orders").doesNotExist());
    }

    @Test
    public void testGetUserByIdDetailsView() throws Exception {
        User user = getUser();

        when(userService.findById(1)).thenReturn(user);

        mockMvc.perform(get("/shop/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Alex"))
                .andExpect(jsonPath("$.email").value("alex@gmail.com"))
                .andExpect(jsonPath("$.address").value("1234 SPB"))
                .andExpect(jsonPath("$.yearOfBirth").value(1998))
                .andExpect(jsonPath("$.phoneNumber").value("1234567890"))
                .andExpect(jsonPath("$.orders").isArray())
                .andExpect(jsonPath("$.orders[0].orderId").value(1))
                .andExpect(jsonPath("$.orders[0].productName").value("Laptop1"))
                .andExpect(jsonPath("$.orders[0].price").value(12000))
                .andExpect(jsonPath("$.orders[0].status").value("выдан"));
    }

    @Test
    public void testCreateUser()  throws Exception {
        User user = new User();
        user.setId(1);
        user.setUsername("Alex");
        user.setEmail("alex@gmail.com");
        user.setAddress("1234 SPB");
        user.setYearOfBirth(1998);
        user.setPhoneNumber("1234567890");

        when(userService.save(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/shop/users/new")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Alex"))
                .andExpect(jsonPath("$.email").value("alex@gmail.com"))
                .andExpect(jsonPath("$.address").value("1234 SPB"))
                .andExpect(jsonPath("$.yearOfBirth").value(1998))
                .andExpect(jsonPath("$.phoneNumber").value("1234567890"));
    }
    @Test
    public void testUpdateUser()  throws Exception {
        User user = new User();
        user.setUsername("Sergey");
        user.setEmail("sergey@gmail.com");
        user.setAddress("4321 SPB");
        user.setYearOfBirth(1993);
        user.setPhoneNumber("0987654321");

        User updatedUser = new User();
        updatedUser.setId(1);
        updatedUser.setUsername("Sergey");
        updatedUser.setEmail("sergey@gmail.com");
        updatedUser.setAddress("4321 SPB");
        updatedUser.setYearOfBirth(1993);
        updatedUser.setPhoneNumber("0987654321");
        when(userService.update(any(User.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/shop/users/1/edit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Sergey"))
                .andExpect(jsonPath("$.email").value("sergey@gmail.com"))
                .andExpect(jsonPath("$.address").value("4321 SPB"))
                .andExpect(jsonPath("$.yearOfBirth").value(1993))
                .andExpect(jsonPath("$.phoneNumber").value("0987654321"));
    }

    @Test
    public void testDeleteUser()  throws Exception {
        User user = getUser();
        doNothing().when(userService).delete(user.getId());
        mockMvc.perform(delete("/shop/users/1"))
                .andExpect(status().isOk());
    }

}
