package com.examly.springapp.api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.api.model.User;
import com.examly.springapp.api.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;

    @PostMapping //register
    public User createUser(@RequestBody User user) {
        User savedUser = userService.createUser(user);
        return savedUser;
    }

    // @PostMapping("/login")
    // public ResponseEntity<?> loginUser(@RequestParam String emailId, @RequestParam String password) {
    //     User existingUser = userService.authenticateuser(emailId, password);
    //     if(existingUser == null) {
    //         return new ResponseEntity<>("Invalid Credentials", HttpStatus.UNAUTHORIZED);
    //     }
    //     String token = JWTUtil.generateToken(emailId);
    //     Map<String, String> response = new HashMap<>();
    //     response.put("Token", token);
    //     return new ResponseEntity<>(response, HttpStatus.OK);
    // }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public Optional<User> getUserById(@PathVariable Long userId) {
        return userService.getUserById(userId);
    }

    @DeleteMapping("/{userId}")
    public void deleteUserById(@PathVariable Long userId) {
        userService.deleteUserById(userId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> putUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User updatedUser = userService.putUser(id, user);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<User> patchUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User patchedUser = userService.patchUser(id, user);
            return new ResponseEntity<>(patchedUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
