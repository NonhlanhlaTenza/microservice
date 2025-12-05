package com.Falcorp.Microservicee.CoreIdentity.service;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.CoreIdentity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public Optional<User> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    // Create new user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Update user
    public Optional<User> updateUser(UUID id, User userDetails) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (!optionalUser.isPresent()) {
            return Optional.empty();
        }

        User user = optionalUser.get();
        user.setFullName(userDetails.getFullName());
        user.setCellNo(userDetails.getCellNo());
        user.setEmail(userDetails.getEmail());
        user.setRole(userDetails.getRole());
        user.setStatus(userDetails.getStatus());
        user.setBusinessUnit(userDetails.getBusinessUnit());
        user.setEmployeeId(userDetails.getEmployeeId());
        user.setEmployeeType(userDetails.getEmployeeType());

        User updatedUser = userRepository.save(user);
        return Optional.of(updatedUser);
    }

    // Delete user
    public boolean deleteUser(UUID id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }
}
