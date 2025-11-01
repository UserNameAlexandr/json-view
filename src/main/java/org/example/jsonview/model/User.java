package org.example.jsonview.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;


@Table(name = "usr")
@Entity
public class User {

    @Id
    @JsonView(Views.UserSummary.class)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Имя пользователя не может быть пустым")
    @JsonView(Views.UserSummary.class)
    private String username;

    @Email (message = "Некорректный email")
    @NotNull(message = "Email не может быть пустым")
    @JsonView(Views.UserSummary.class)
    private String email;

    @Min(1900)
    @JsonView(Views.UserDetails.class)
    private Integer yearOfBirth;

    @JsonView(Views.UserDetails.class)
    private String address;

    @JsonView(Views.UserDetails.class)
    private String phoneNumber;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonView(Views.UserDetails.class)
    @JsonManagedReference
    private List<Order> orders;


    public User(String username, String email, int yearOfBirth, String address, String phoneNumber) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.yearOfBirth = yearOfBirth;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public User() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(Integer yearOfBirth) {
        this.yearOfBirth = yearOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Order> getOrders() {
        return orders;
    }
    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

}
