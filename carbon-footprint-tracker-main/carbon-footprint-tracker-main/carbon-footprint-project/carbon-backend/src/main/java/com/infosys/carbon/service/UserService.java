package com.infosys.carbon.service;

import com.infosys.carbon.entity.User;
import com.infosys.carbon.repository.UserRepository;
import com.infosys.carbon.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Login
    public User login(String email, String password) {
        logger.info("Login attempt for user: {}", email);

        if (email == null) {
            throw new RuntimeException("Email is required");
        }

        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent() &&
            userOpt.get().getPassword().equals(password)) {
            
            logger.info("Login successful for user: {}", email);
            return userOpt.get();
        }

        logger.warn("Login failed for user: {}", email);
        throw new RuntimeException("Invalid email or password");
    }
}





