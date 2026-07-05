package com.examly.springapp.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.api.model.User;
import com.examly.springapp.api.repositories.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    // @Autowired
    // private PasswordEncoder encoder;

    public User createUser(User user) {
        // user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // public User authenticateuser(String email, String password) {
    //     return userRepository.findByEmailId(email).filter(user->encoder.matches(password, user.getPassword())).orElse(null);
    // }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

    public User putUser(Long id, User updatedUser) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
        existingUser.setName(updatedUser.getName());
        existingUser.setMobileNo(updatedUser.getMobileNo());
        existingUser.setEmailId(updatedUser.getEmailId());
        existingUser.setAddress(updatedUser.getAddress());
        return userRepository.save(existingUser);
    }

    public User patchUser(Long id, User updatedUser) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
        if (updatedUser.getName() != null) {
            existingUser.setName(updatedUser.getName());
        }
        if (updatedUser.getMobileNo() != null) {
            existingUser.setMobileNo(updatedUser.getMobileNo());
        }
        if (updatedUser.getEmailId() != null) {
            existingUser.setEmailId(updatedUser.getEmailId());
        }
        if (updatedUser.getAddress() != null) {
            existingUser.setAddress(updatedUser.getAddress());
        }
        return userRepository.save(existingUser);
    }
}
