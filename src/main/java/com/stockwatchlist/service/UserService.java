package com.stockwatchlist.service;

import com.stockwatchlist.model.User;
import com.stockwatchlist.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- REQUIRED IMPORT

import java.util.Optional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Existing registration method (REQUIRED by UserController)
    @Transactional // <-- ANNOTATION ADDED: Guarantees database COMMIT for new users
    public User registerUser(User user) {
        if (user.getJoinDate() == null) {
            user.setJoinDate(LocalDateTime.now());
        }
        return userRepository.save(user);
    }

    // Existing update method (PUT) (REQUIRED by UserController)
    @Transactional // <-- ANNOTATION ADDED: Guarantees database COMMIT for updates
    public User updateUser(Long userId, User userDetails) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();

            // Update the fields (excluding email/joinDate)
            existingUser.setName(userDetails.getName());
            existingUser.setContactNo(userDetails.getContactNo());

            // Save the updated user back to the database
            return userRepository.save(existingUser);
        } else {
            // User not found
            return null;
        }
    }

    // REQUIRED: Finds all users in the database for the dashboard (READ operation)
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    // REQUIRED: Gets a User by ID (needed for linking) (READ operation)
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }
}