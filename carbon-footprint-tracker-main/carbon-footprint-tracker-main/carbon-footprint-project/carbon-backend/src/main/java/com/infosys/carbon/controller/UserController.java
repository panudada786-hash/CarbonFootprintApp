package com.infosys.carbon.controller;

import com.infosys.carbon.entity.User;
import com.infosys.carbon.service.UserService;
import com.infosys.carbon.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    // Login → JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {

        User user = userService.login(
                body.get("email"),
                body.get("password")
        );

        String token = jwtUtil.generateToken(user.getEmail());

        return ResponseEntity.ok(Map.of(
            "token", token,
            "userId", user.getId(),
            "name", user.getName(),
            "email", user.getEmail()
        ));
    }
}


