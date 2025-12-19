package com.bank.backend.service;


import com.bank.backend.model.User;
import com.bank.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor  // Automatically injects UserRepository
public class UserService {

    private final UserRepository userRepository;

    // 1. CREATE - Register/Save user
    public User registerUser(User user) {
        // Add timestamps before saving
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // 2. READ - Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();  // Uses JpaRepository's findAll()
    }

    public boolean deleteUser(String email){
        User user=userRepository.findByEmail(email);
        if(user==null){
            return false;
        }
        try{
            userRepository.delete(user);
            return true;
        }catch(Exception e){
            return false;
        }
    }
}