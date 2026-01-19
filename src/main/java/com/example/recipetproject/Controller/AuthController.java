package com.example.recipetproject.Controller;

import com.example.recipetproject.Dto.LoginRequest;
import com.example.recipetproject.Repository.UserRepository;
import com.example.recipetproject.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private final JwtUtil jwtUtil;
    @Autowired
    private final UserRepository userRepository;

    public AuthController(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }
    @PostMapping("/authenticate")
    public ResponseEntity<String> authenticate(@RequestBody LoginRequest loginRequest)
    {
        final UserDetails userDetails=userRepository.findByEmail(loginRequest.getEmail());
        if(userDetails!=null)
        {
            String token=jwtUtil.generateToken(userDetails);
            return ResponseEntity.ok(token);
        }
        return  ResponseEntity.status(400).body("user was not found...");
    }
}
