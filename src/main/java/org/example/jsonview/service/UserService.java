package org.example.jsonview.service;

import org.example.jsonview.exeption.UserNotFoundException;
import org.example.jsonview.model.User;
import org.example.jsonview.repository.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    @Transactional
    public List<User> findAll() {
        return userRepo.findAll();
    }
    @Transactional
    public User findById (int id) {
        if(userRepo.findById(id).isEmpty()) throw new UserNotFoundException("User not found");
        return userRepo.findById(id).orElse(null);
    }
    @Transactional
    public User save(User user) {
        return userRepo.save(user);
    }
    @Transactional
    public User update(User user) {
        User existingUser = userRepo.findById(user.getId()).orElse(null);
        if(existingUser == null) throw new UserNotFoundException("User not found");
        if(!user.getUsername().isEmpty()) existingUser.setUsername(user.getUsername());
        if(!user.getEmail().isEmpty()) existingUser.setEmail(user.getEmail());
        if(user.getYearOfBirth() != null) existingUser.setYearOfBirth(user.getYearOfBirth());
        if(!user.getPhoneNumber().isEmpty()) existingUser.setPhoneNumber(user.getPhoneNumber());
        if(!user.getAddress().isEmpty()) existingUser.setAddress(user.getAddress());
        return userRepo.save(existingUser);
    }
    @Transactional
    public void delete (int id) {
        if (userRepo.findById(id).isEmpty()) throw new UserNotFoundException("User not found");
        userRepo.deleteById(id);
    }

}
