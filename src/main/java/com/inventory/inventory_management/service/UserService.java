
package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.inventory.inventory_management.entity.User;
import com.inventory.inventory_management.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Register User
    public User registerUser(User user) {

        // Check duplicate email
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Validate password
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new RuntimeException("Password cannot be empty");
        }

        // Encrypt password using BCrypt
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set default role
        user.setRole("STAFF");

        // Save user in database
        return userRepository.save(user);
    }

    // 2. Login User
    public User loginUser(String email, String password) {

        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password"));

        // Validate password
        if (password == null ||
            !passwordEncoder.matches(password, user.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    // 3. Get All Users
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    // 4. Get User By ID
    public User getUserById(Integer id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "User not found with ID: " + id));
    }

    // 5. Find User By Email
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException(
                        "User not found with email: " + email));
    }

    // 6. Delete User
    public void deleteUser(Integer id) {

        User user = getUserById(id);

        userRepository.delete(user);
    }
}
