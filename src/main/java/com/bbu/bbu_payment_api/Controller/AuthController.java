package com.bbu.bbu_payment_api.Controller;

import com.bbu.bbu_payment_api.JWT.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil = new JwtUtil(); // or @Autowired

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // In real app, validate username/password with DB
        if ("admin".equals(username) && "123".equals(password)) {
            return jwtUtil.generateToken(username);
        }
        throw new RuntimeException("Invalid credentials");
    }
}
