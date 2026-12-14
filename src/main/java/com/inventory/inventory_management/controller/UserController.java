
package com.inventory.inventory_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.inventory.inventory_management.dto.LoginRequest;
import com.inventory.inventory_management.dto.LoginResponse;
import com.inventory.inventory_management.dto.UserResponse;
import com.inventory.inventory_management.entity.User;
import com.inventory.inventory_management.security.JwtService;
import com.inventory.inventory_management.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    // Register user
    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody User user) {

        User savedUser = userService.registerUser(user);

        return new UserResponse(savedUser);
    }

    // Login user and generate JWT
    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody LoginRequest request) {

        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
                token,
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }

    // Get all users
    @GetMapping
    public List<UserResponse> getAllUsers() {

        return userService.getAllUsers()
                .stream()
                .map(UserResponse::new)
                .toList();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Integer id) {

        User user = userService.getUserById(id);

        return new UserResponse(user);
    }

    // Delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }
}
